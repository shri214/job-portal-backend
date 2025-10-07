package com.jobPortal.jobPortal.exception;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleUserAlreadyExists(UserAlreadyExistsException e) {
        log.error("User already exists: {}", e.getMessage());
        return buildErrorResponse(HttpStatus.CONFLICT, "USER_ALREADY_EXISTS", e.getMessage());
    }



    @ExceptionHandler(ResourcesNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFoundResponse(ResourcesNotFoundException e){
        return buildErrorResponse(HttpStatus.NOT_FOUND, "NOT_FOUND", e.getMessage());
    }

    @ExceptionHandler(UserAccountDissabled.class)
    public ResponseEntity<Map<String, Object>> handleUserAccountDissabled(UserAccountDissabled e){
        return buildErrorResponse(HttpStatus.NOT_ACCEPTABLE, "Not_Acceptable", e.getMessage());
    }

    @ExceptionHandler(InvalidUserDataException.class)
    public ResponseEntity<Map<String, Object>>handleInvalidUserDataException(InvalidUserDataException e){
        return buildErrorResponse(HttpStatus.NOT_FOUND, "Not_Found", e.getMessage());
    }


    @ExceptionHandler(UnauthorizedAccessException.class)
    public ResponseEntity<Map<String, Object>> handleUnauthorizedAccess(UnauthorizedAccessException e) {
        log.error("Unauthorized access: {}", e.getMessage());
        return buildErrorResponse(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED_ACCESS", e.getMessage());
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception e) {
        log.error("Unexpected error occurred: {}", e.getMessage(), e);
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", "An unexpected error occurred");
    }


    private ResponseEntity<Map<String, Object>> buildErrorResponse(HttpStatus status, String errorCode, String message) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", Instant.now());
        errorResponse.put("status", status.value());
        errorResponse.put("error", status.getReasonPhrase());
        errorResponse.put("errorCode", errorCode);
        errorResponse.put("message", message);

        return new ResponseEntity<>(errorResponse, status);
    }
}
