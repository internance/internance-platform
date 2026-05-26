package com.internance.common.exception;

import java.util.Objects;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {

	private final ErrorCode errorCode;

	public BusinessException(ErrorCode errorCode) {
		super(requireErrorCode(errorCode).message());
		this.errorCode = errorCode;
	}

	public BusinessException(ErrorCode errorCode, String message) {
		super(message);
		this.errorCode = requireErrorCode(errorCode);
	}

	public BusinessException(ErrorCode errorCode, Throwable cause) {
		super(requireErrorCode(errorCode).message(), cause);
		this.errorCode = errorCode;
	}

	public BusinessException(ErrorCode errorCode, String message, Throwable cause) {
		super(message, cause);
		this.errorCode = requireErrorCode(errorCode);
	}

	private static ErrorCode requireErrorCode(ErrorCode errorCode) {
		return Objects.requireNonNull(errorCode, "errorCode must not be null");
	}
}
