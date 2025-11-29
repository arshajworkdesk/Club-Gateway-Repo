package com.ukclub.gateway.config;

import com.ukclub.gateway.constants.GatewayConstants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Gateway Route Configuration
 * Defines routes to backend services
 * Service URLs are read from .env file via application.properties
 */
@Configuration
public class GatewayConfig {

    @Value("${AUTH_SERVICE_URL}")
    private String authServiceUrl;

    @Value("${MEMBER_SERVICE_URL}")
    private String memberServiceUrl;



    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Public Routes (No JWT Required)
                
                // User Login - Public (all roles)
                .route(GatewayConstants.ROUTE_ID_USER_LOGIN, r -> r
                        .path(GatewayConstants.ROUTE_PATH_LOGIN)
                        .uri(authServiceUrl))
                
                // Member Registration - Public
                .route(GatewayConstants.ROUTE_ID_MEMBER_REGISTER, r -> r
                        .path(GatewayConstants.ROUTE_PATH_MEMBERSHIP_REGISTER)
                        .uri(memberServiceUrl))
                
                // OTP Endpoints - Public
                .route(GatewayConstants.ROUTE_ID_SEND_OTP, r -> r
                        .path(GatewayConstants.ROUTE_PATH_SEND_OTP)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_VERIFY_OTP, r -> r
                        .path(GatewayConstants.ROUTE_PATH_VERIFY_OTP)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_RESEND_OTP, r -> r
                        .path(GatewayConstants.ROUTE_PATH_RESEND_OTP)
                        .uri(memberServiceUrl))
                
                // Get Approved Members - Public
                .route(GatewayConstants.ROUTE_ID_MEMBERS_PUBLIC, r -> r
                        .path(GatewayConstants.ROUTE_PATH_MEMBERS)
                        .uri(memberServiceUrl))
                
                // Contact Form - Public
                .route(GatewayConstants.ROUTE_ID_CONTACT, r -> r
                        .path(GatewayConstants.ROUTE_PATH_CONTACT)
                        .uri(memberServiceUrl))
                
                // Club Images - Public (Static Resources)
                .route(GatewayConstants.ROUTE_ID_CLUB_IMAGES, r -> r
                        .path(GatewayConstants.ROUTE_PATH_CLUB_IMAGES_STATIC)
                        .uri(memberServiceUrl))
                
                // File Upload - Public
                .route(GatewayConstants.ROUTE_ID_UPLOAD_PROFILE_PICTURE, r -> r
                        .path(GatewayConstants.ROUTE_PATH_UPLOAD_PROFILE_PICTURE)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_UPLOAD_CLUB_IMAGE, r -> r
                        .path(GatewayConstants.ROUTE_PATH_UPLOAD_CLUB_IMAGE)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_UPLOAD_CLUB_LOGO, r -> r
                        .path(GatewayConstants.ROUTE_PATH_UPLOAD_CLUB_LOGO)
                        .uri(memberServiceUrl))
                
                // Image Serving - Public (API endpoints)
                .route(GatewayConstants.ROUTE_ID_CLUB_IMAGES_API, r -> r
                        .path(GatewayConstants.ROUTE_PATH_CLUB_IMAGES)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_PROFILE_PICTURES_API, r -> r
                        .path(GatewayConstants.ROUTE_PATH_PROFILE_PICTURES)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_CLUB_LOGOS_API, r -> r
                        .path(GatewayConstants.ROUTE_PATH_CLUB_LOGOS)
                        .uri(memberServiceUrl))
                
                // Club Details - Public
                .route(GatewayConstants.ROUTE_ID_CLUB_DETAILS, r -> r
                        .path(GatewayConstants.ROUTE_PATH_CLUB_DETAILS)
                        .uri(memberServiceUrl))
                
                // Password Reset Endpoints - Public
                .route(GatewayConstants.ROUTE_ID_FORGOT_PASSWORD, r -> r
                        .path(GatewayConstants.ROUTE_PATH_FORGOT_PASSWORD)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_VERIFY_RESET_OTP, r -> r
                        .path(GatewayConstants.ROUTE_PATH_VERIFY_RESET_OTP)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_RESET_PASSWORD, r -> r
                        .path(GatewayConstants.ROUTE_PATH_RESET_PASSWORD)
                        .uri(memberServiceUrl))
                
                // Change Password - Protected (JWT Required)
                .route(GatewayConstants.ROUTE_ID_CHANGE_PASSWORD, r -> r
                        .path(GatewayConstants.ROUTE_PATH_CHANGE_PASSWORD)
                        .uri(memberServiceUrl))
                
                // Admin Member Management - Protected (JWT Required)
                .route(GatewayConstants.ROUTE_ID_ADMIN_PENDING_MEMBERS, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_PENDING_MEMBERS)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_APPROVE_MEMBER, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_APPROVE_MEMBER)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_REJECT_MEMBER, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_REJECT_MEMBER)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_ASSIGN_ADMIN, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_ASSIGN_ADMIN)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_ASSIGN_MANAGER, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_ASSIGN_MANAGER)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_ADMINS, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_ADMINS)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_MANAGERS, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_MANAGERS)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_MEMBERS, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_MEMBERS)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_CLUB_DETAILS, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_CLUB_DETAILS)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_REMOVE_MEMBER, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_REMOVE_MEMBER)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_DEMOTE_MANAGER, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_DEMOTE_MANAGER)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_PROMOTE_MANAGER, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_PROMOTE_MANAGER)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_AUDIT_LOGS, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_AUDIT_LOGS)
                        .uri(memberServiceUrl))
                
                // Admin Contact Messages - Protected (JWT Required, Admin/Manager Only)
                .route(GatewayConstants.ROUTE_ID_ADMIN_CONTACT_MESSAGES, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_CONTACT_MESSAGES)
                        .uri(memberServiceUrl))
                
                // Profile Update Endpoints - Protected (JWT Required, All Authenticated Users)
                .route(GatewayConstants.ROUTE_ID_ADMIN_UPDATE_PROFILE, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_UPDATE_PROFILE)
                        .uri(memberServiceUrl))
                
                .route(GatewayConstants.ROUTE_ID_ADMIN_UPDATE_PROFILE_PICTURE, r -> r
                        .path(GatewayConstants.ROUTE_PATH_ADMIN_UPDATE_PROFILE_PICTURE)
                        .uri(memberServiceUrl))
                
                .build();
    }
}

