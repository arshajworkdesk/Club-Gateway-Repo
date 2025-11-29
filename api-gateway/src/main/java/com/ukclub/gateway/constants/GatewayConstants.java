package com.ukclub.gateway.constants;

import java.util.Arrays;
import java.util.List;

/**
 * Gateway Constants
 * Centralized constants for API Gateway configuration
 */
public class GatewayConstants {



    // Public endpoints that don't require JWT authentication
    public static final List<String> PUBLIC_ENDPOINTS = Arrays.asList(
            "/api/login",
            "/api/membership/register",
            "/api/membership/send-otp",
            "/api/membership/verify-otp",
            "/api/membership/resend-otp",
            "/api/members",
            "/api/contact",
            "/api/upload/profile-picture",
            "/api/upload/club-image",
            "/api/upload/club-logo",
            "/api/club-details",
            "/api/club-images/",
            "/api/profile-pictures/",
            "/api/club-logos/",
            "/api/auth/forgot-password",
            "/api/auth/verify-reset-otp",
            "/api/auth/reset-password"
    );

    // JWT Authentication constants
    public static final String BEARER_PREFIX = "Bearer ";
    public static final String AUTHORIZATION_HEADER = "Authorization";
    
    // User info header names (passed to downstream services)
    public static final String HEADER_USER_ID = "X-User-Id";
    public static final String HEADER_USER_EMAIL = "X-User-Email";
    public static final String HEADER_USER_ROLE = "X-User-Role";
    
    // HTTP Headers
    public static final String CONTENT_TYPE_HEADER = "Content-Type";
    public static final String CONTENT_TYPE_JSON = "application/json";
    
    // Exposed headers (header names only - values come from properties)
    public static final List<String> CORS_EXPOSED_HEADERS = Arrays.asList(
            AUTHORIZATION_HEADER,
            CONTENT_TYPE_HEADER
    );
    
    // Error Messages
    public static final String ERROR_MISSING_TOKEN = "Missing or invalid authorization token";
    public static final String ERROR_INVALID_TOKEN = "Invalid or expired token";
    
    // JWT Claim Keys
    public static final String JWT_CLAIM_USER_ID = "userId";
    public static final String JWT_CLAIM_ROLE = "role";
    public static final String JWT_CLAIM_SUBJECT = "subject";
    
    // JSON Response Format
    public static final String JSON_SUCCESS_FIELD = "success";
    public static final String JSON_MESSAGE_FIELD = "message";
    public static final String JSON_ERROR_FORMAT = "{\"" + JSON_SUCCESS_FIELD + "\": false, \"" + JSON_MESSAGE_FIELD + "\": \"%s\"}";
    
    // Route Paths - Public Endpoints
    public static final String ROUTE_PATH_LOGIN = "/api/login";
    public static final String ROUTE_PATH_MEMBERSHIP_REGISTER = "/api/membership/register";
    public static final String ROUTE_PATH_SEND_OTP = "/api/membership/send-otp";
    public static final String ROUTE_PATH_VERIFY_OTP = "/api/membership/verify-otp";
    public static final String ROUTE_PATH_RESEND_OTP = "/api/membership/resend-otp";
    public static final String ROUTE_PATH_MEMBERS = "/api/members";
    public static final String ROUTE_PATH_CONTACT = "/api/contact";
    public static final String ROUTE_PATH_UPLOAD_PROFILE_PICTURE = "/api/upload/profile-picture";
    public static final String ROUTE_PATH_UPLOAD_CLUB_IMAGE = "/api/upload/club-image";
    public static final String ROUTE_PATH_UPLOAD_CLUB_LOGO = "/api/upload/club-logo";
    public static final String ROUTE_PATH_CLUB_IMAGES = "/api/club-images/**";
    public static final String ROUTE_PATH_PROFILE_PICTURES = "/api/profile-pictures/**";
    public static final String ROUTE_PATH_CLUB_LOGOS = "/api/club-logos/**";
    public static final String ROUTE_PATH_CLUB_IMAGES_STATIC = "/club-images/**";
    public static final String ROUTE_PATH_CLUB_DETAILS = "/api/club-details";
    
    // Route Paths - Password Reset Endpoints
    public static final String ROUTE_PATH_FORGOT_PASSWORD = "/api/auth/forgot-password";
    public static final String ROUTE_PATH_VERIFY_RESET_OTP = "/api/auth/verify-reset-otp";
    public static final String ROUTE_PATH_RESET_PASSWORD = "/api/auth/reset-password";
    public static final String ROUTE_PATH_CHANGE_PASSWORD = "/api/auth/change-password";
    
    // Route Paths - Admin Endpoints
    public static final String ROUTE_PATH_ADMIN_PENDING_MEMBERS = "/api/admin/pending-members";
    public static final String ROUTE_PATH_ADMIN_APPROVE_MEMBER = "/api/admin/approve-member/**";
    public static final String ROUTE_PATH_ADMIN_REJECT_MEMBER = "/api/admin/reject-member/**";
    public static final String ROUTE_PATH_ADMIN_ASSIGN_ADMIN = "/api/admin/assign-admin/**";
    public static final String ROUTE_PATH_ADMIN_ASSIGN_MANAGER = "/api/admin/assign-manager/**";
    public static final String ROUTE_PATH_ADMIN_ADMINS = "/api/admin/admins";
    public static final String ROUTE_PATH_ADMIN_MANAGERS = "/api/admin/managers";
    public static final String ROUTE_PATH_ADMIN_MEMBERS = "/api/admin/members";
    public static final String ROUTE_PATH_ADMIN_CLUB_DETAILS = "/api/admin/club-details";
    public static final String ROUTE_PATH_ADMIN_REMOVE_MEMBER = "/api/admin/remove-member/**";
    public static final String ROUTE_PATH_ADMIN_DEMOTE_MANAGER = "/api/admin/demote-manager/**";
    public static final String ROUTE_PATH_ADMIN_PROMOTE_MANAGER = "/api/admin/promote-manager/**";
    public static final String ROUTE_PATH_ADMIN_AUDIT_LOGS = "/api/admin/audit-logs";
    public static final String ROUTE_PATH_ADMIN_CONTACT_MESSAGES = "/api/admin/contact-messages/**";
    public static final String ROUTE_PATH_ADMIN_UPDATE_PROFILE = "/api/admin/profile";
    public static final String ROUTE_PATH_ADMIN_UPDATE_PROFILE_PICTURE = "/api/admin/profile-picture";
    
    // Route IDs
    public static final String ROUTE_ID_USER_LOGIN = "user-login";
    public static final String ROUTE_ID_MEMBER_REGISTER = "member-register";
    public static final String ROUTE_ID_SEND_OTP = "send-otp";
    public static final String ROUTE_ID_VERIFY_OTP = "verify-otp";
    public static final String ROUTE_ID_RESEND_OTP = "resend-otp";
    public static final String ROUTE_ID_MEMBERS_PUBLIC = "members-public";
    public static final String ROUTE_ID_CONTACT = "contact";
    public static final String ROUTE_ID_CLUB_IMAGES = "club-images";
    public static final String ROUTE_ID_UPLOAD_PROFILE_PICTURE = "upload-profile-picture";
    public static final String ROUTE_ID_UPLOAD_CLUB_IMAGE = "upload-club-image";
    public static final String ROUTE_ID_UPLOAD_CLUB_LOGO = "upload-club-logo";
    public static final String ROUTE_ID_CLUB_IMAGES_API = "club-images-api";
    public static final String ROUTE_ID_PROFILE_PICTURES_API = "profile-pictures-api";
    public static final String ROUTE_ID_CLUB_LOGOS_API = "club-logos-api";
    public static final String ROUTE_ID_CLUB_DETAILS = "club-details";
    public static final String ROUTE_ID_FORGOT_PASSWORD = "forgot-password";
    public static final String ROUTE_ID_VERIFY_RESET_OTP = "verify-reset-otp";
    public static final String ROUTE_ID_RESET_PASSWORD = "reset-password";
    public static final String ROUTE_ID_CHANGE_PASSWORD = "change-password";
    public static final String ROUTE_ID_ADMIN_PENDING_MEMBERS = "admin-pending-members";
    public static final String ROUTE_ID_ADMIN_APPROVE_MEMBER = "admin-approve-member";
    public static final String ROUTE_ID_ADMIN_REJECT_MEMBER = "admin-reject-member";
    public static final String ROUTE_ID_ADMIN_ASSIGN_ADMIN = "admin-assign-admin";
    public static final String ROUTE_ID_ADMIN_ASSIGN_MANAGER = "admin-assign-manager";
    public static final String ROUTE_ID_ADMIN_ADMINS = "admin-admins";
    public static final String ROUTE_ID_ADMIN_MANAGERS = "admin-managers";
    public static final String ROUTE_ID_ADMIN_MEMBERS = "admin-members";
    public static final String ROUTE_ID_ADMIN_CLUB_DETAILS = "admin-club-details";
    public static final String ROUTE_ID_ADMIN_REMOVE_MEMBER = "admin-remove-member";
    public static final String ROUTE_ID_ADMIN_DEMOTE_MANAGER = "admin-demote-manager";
    public static final String ROUTE_ID_ADMIN_PROMOTE_MANAGER = "admin-promote-manager";
    public static final String ROUTE_ID_ADMIN_AUDIT_LOGS = "admin-audit-logs";
    public static final String ROUTE_ID_ADMIN_CONTACT_MESSAGES = "admin-contact-messages";
    public static final String ROUTE_ID_ADMIN_UPDATE_PROFILE = "admin-update-profile";
    public static final String ROUTE_ID_ADMIN_UPDATE_PROFILE_PICTURE = "admin-update-profile-picture";
    
    // Filter order (higher priority = lower number)
    public static final int JWT_FILTER_ORDER = -100;

    // Private constructor to prevent instantiation
    private GatewayConstants() {
        throw new UnsupportedOperationException("Constants class cannot be instantiated");
    }
}

