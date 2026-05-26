package com.internance.common.exception;

import java.util.stream.Collectors;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.internance.common.response.ApiResponse;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException ex) {
		ErrorCode errorCode = ex.getErrorCode();
		log.warn("BusinessException: code={}, message={}", errorCode.code(), ex.getMessage());
		return ResponseEntity
				.status(errorCode.status())
				.body(ApiResponse.error(errorCode.code(), ex.getMessage()));
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiResponse<Void>> handleConstraintViolation(ConstraintViolationException ex) {
		String message = ex.getConstraintViolations().stream()
				.map(v -> v.getPropertyPath() + " " + v.getMessage())
				.collect(Collectors.joining(", "));
		log.warn("ConstraintViolationException: {}", message);
		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(ApiResponse.error(CommonErrorCode.INVALID_INPUT.code(), message));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Void>> handleUnexpected(Exception ex) {
		log.error("Unexpected exception", ex);
		ErrorCode code = CommonErrorCode.INTERNAL_ERROR;
		return ResponseEntity
				.status(code.status())
				.body(ApiResponse.error(code.code(), code.message()));
	}

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException ex,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request) {
		String message = ex.getBindingResult().getAllErrors().stream()
				.map(GlobalExceptionHandler::formatObjectError)
				.collect(Collectors.joining(", "));
		log.warn("MethodArgumentNotValidException: {}", message);
		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(ApiResponse.error(CommonErrorCode.INVALID_INPUT.code(), message));
	}

	private static String formatObjectError(ObjectError error) {
		if (error instanceof FieldError fieldError) {
			return fieldError.getField() + " " + fieldError.getDefaultMessage();
		}
		return error.getObjectName() + " " + error.getDefaultMessage();
	}
}
