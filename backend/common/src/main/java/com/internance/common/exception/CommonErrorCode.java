package com.internance.common.exception;

import org.springframework.http.HttpStatus;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum CommonErrorCode implements ErrorCode {

	INVALID_INPUT("COMMON_400", HttpStatus.BAD_REQUEST, "Invalid input."),
	UNAUTHORIZED("COMMON_401", HttpStatus.UNAUTHORIZED, "Unauthorized."),
	FORBIDDEN("COMMON_403", HttpStatus.FORBIDDEN, "Forbidden."),
	NOT_FOUND("COMMON_404", HttpStatus.NOT_FOUND, "Resource not found."),
	METHOD_NOT_ALLOWED("COMMON_405", HttpStatus.METHOD_NOT_ALLOWED, "Method not allowed."),
	CONFLICT("COMMON_409", HttpStatus.CONFLICT, "Conflict."),
	INTERNAL_ERROR("COMMON_500", HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error.");

	private final String code;
	private final HttpStatus status;
	private final String message;

	@Override
	public String code() {
		return code;
	}

	@Override
	public HttpStatus status() {
		return status;
	}

	@Override
	public String message() {
		return message;
	}
}
