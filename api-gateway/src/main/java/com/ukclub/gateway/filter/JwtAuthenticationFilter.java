package com.ukclub.gateway.filter;

import com.ukclub.gateway.constants.GatewayConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

/**
 * JWT Authentication Filter
 * Validates JWT tokens for protected endpoints
 * Skips validation for public endpoints
 * 
 * Like a bouncer at a club: checks your ID (JWT) at the door, and if valid, gives you a wristband (headers) 
 * so you don’t need to show ID again inside.
 */
@Slf4j
@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Value("${jwt.secret:your-256-bit-secret-key-change-this-in-production-minimum-32-characters}")
    private String jwtSecret;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // Skip JWT validation for public endpoints
        if (isPublicEndpoint(path)) {
            log.debug("Skipping JWT validation for public endpoint: {}", path);
            return chain.filter(exchange);
        }

        log.debug("JWT filter processing protected endpoint: {}", path);
        
        // Extract token from Authorization header
        String authHeader = request.getHeaders().getFirst(GatewayConstants.AUTHORIZATION_HEADER);
        log.debug("Authorization header present: {}", authHeader != null);
        if (authHeader != null) {
            log.debug("Authorization header value: {}", authHeader.substring(0, Math.min(20, authHeader.length())) + "...");
        }
        
        String token = extractToken(request);
        log.debug("Extracted token present: {}", token != null);
        
        if (token == null || token.isEmpty()) {
            log.warn("Missing or empty token for protected endpoint: {}", path);
            log.warn("Request headers: {}", request.getHeaders().keySet());
            return onError(exchange, GatewayConstants.ERROR_MISSING_TOKEN, HttpStatus.UNAUTHORIZED);
        }

        try {
            // Validate token
            Claims claims = validateToken(token);
            log.debug("Token validated successfully for user: {}", claims.getSubject());
            
            // Add user info to request headers for downstream services
            ServerHttpRequest modifiedRequest = request.mutate()
                    .header(GatewayConstants.HEADER_USER_ID, String.valueOf(claims.get(GatewayConstants.JWT_CLAIM_USER_ID)))
                    .header(GatewayConstants.HEADER_USER_EMAIL, claims.getSubject())
                    .header(GatewayConstants.HEADER_USER_ROLE, (String) claims.get(GatewayConstants.JWT_CLAIM_ROLE))
                    .build();

            return chain.filter(exchange.mutate().request(modifiedRequest).build());
            
        } catch (Exception e) {
            log.error("JWT validation failed for path {}: {}", path, e.getMessage());
            log.error("Exception details: ", e);
            return onError(exchange, GatewayConstants.ERROR_INVALID_TOKEN, HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * Check if endpoint is public (no JWT required)
     */
    private boolean isPublicEndpoint(String path) {
        return GatewayConstants.PUBLIC_ENDPOINTS.stream().anyMatch(path::startsWith);
    }

    /**
     * Extract JWT token from Authorization header
     */
    private String extractToken(ServerHttpRequest request) {
        String authHeader = request.getHeaders().getFirst(GatewayConstants.AUTHORIZATION_HEADER);
        
        if (authHeader == null) {
            log.debug("No Authorization header found in request");
            return null;
        }
        
        if (!authHeader.startsWith(GatewayConstants.BEARER_PREFIX)) {
            log.warn("Authorization header does not start with Bearer prefix. Header: {}", authHeader.substring(0, Math.min(50, authHeader.length())));
            return null;
        }
        
        String token = authHeader.substring(GatewayConstants.BEARER_PREFIX.length()).trim();
        if (token.isEmpty()) {
            log.warn("Token is empty after extracting from Bearer prefix");
            return null;
        }
        
        log.debug("Token extracted successfully (length: {})", token.length());
        return token;
    }

    /**
     * Validate JWT token and extract claims
     */
    private Claims validateToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Handle authentication errors
     */
    private Mono<Void> onError(ServerWebExchange exchange, String message, HttpStatus status) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().add(GatewayConstants.CONTENT_TYPE_HEADER, GatewayConstants.CONTENT_TYPE_JSON);
        
        String errorBody = String.format(GatewayConstants.JSON_ERROR_FORMAT, message);
        
        return response.writeWith(
                Mono.just(response.bufferFactory().wrap(errorBody.getBytes(StandardCharsets.UTF_8)))
        );
    }

    @Override
    public int getOrder() {
        // Set high priority to run before other filters
        return GatewayConstants.JWT_FILTER_ORDER;
    }
}

