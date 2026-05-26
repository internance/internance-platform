package com.internance.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
		boolean success,
		T data,
		ErrorPayload error,
		Instant timestamp
) {

	public static <T> ApiResponse<T> ok(T data) {
		return new ApiResponse<>(true, data, null, Instant.now());
	}

	public static ApiResponse<Void> ok() {
		return new ApiResponse<>(true, null, null, Instant.now());
	}

	public static ApiResponse<Void> error(String code, String message) {
		return new ApiResponse<>(false, null, new ErrorPayload(code, message), Instant.now());
	}

	public record ErrorPayload(String code, String message) {
	}
}
