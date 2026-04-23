package com.beans.lib_service_auth.constant;

import com.beans.lib_common.constant.ErrorCode;

public class AuthErrorCode {

    private static final String AUTH_ERROR_PREFIX = "AUTH_";

    public static final String AUTH_INVALID_CREDENTIALS = AUTH_ERROR_PREFIX + ErrorCode.INVALID_RESOURCE;
    public static final String AUTH_USER_NOT_FOUND = AUTH_ERROR_PREFIX + ErrorCode.RESOURCE_NOT_FOUND;
    public static final String AUTH_USER_DUPLICATE_RESOURCE = AUTH_ERROR_PREFIX + ErrorCode.DUPLICATE_RESOURCE;
    public static final String AUTH_USER_INACTIVE = AUTH_ERROR_PREFIX + ErrorCode.INACTIVE_RESOURCE;
    public static final String AUTHORIZATION_FAILED = AUTH_ERROR_PREFIX + ErrorCode.AUTHORIZATION;
    public static final String AUTH_FORBIDDEN = AUTH_ERROR_PREFIX + ErrorCode.FORBIDDEN;
    public static final String AUTH_NOT_NULL = AUTH_ERROR_PREFIX + ErrorCode.RESOURCE_NOT_NULL;
}
