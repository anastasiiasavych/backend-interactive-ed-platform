package com.ed.your_safety_24.controller.common;

import com.ed.your_safety_24.dto.ApiResponse;
import com.ed.your_safety_24.exception.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Slf4j
public abstract class BaseController {

    /**
     * Success response with data
     */
    protected <T> ResponseEntity<ApiResponse<T>> success(T data) {
        return ResponseEntity.ok(ApiResponse.success(data));
    }

    /**
     * Success response with custom message
     */
    protected <T> ResponseEntity<ApiResponse<T>> success(String message, T data) {
        return ResponseEntity.ok(ApiResponse.success(message, data));
    }

    /**
     * Success response without data
     */
    protected ResponseEntity<ApiResponse<Void>> success() {
        return ResponseEntity.ok(ApiResponse.success("Operation successful", null));
    }

    /**
     * Error response
     */
    protected <T> ResponseEntity<ApiResponse<T>> error(String message) {
        log.error("Error: {}", message);
        return ResponseEntity.badRequest().body(ApiResponse.error(message));
    }

    /**
     * Error response with status code
     */
    protected <T> ResponseEntity<ApiResponse<T>> error(String message, HttpStatus status) {
        log.error("Error: {} (Status: {})", message, status);
        return ResponseEntity.status(status).body(ApiResponse.error(message));
    }

    /**
     * Created response
     */
    protected <T> ResponseEntity<ApiResponse<T>> created(T data) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(data));
    }

    /**
     * Updated response
     */
    protected <T> ResponseEntity<ApiResponse<T>> updated(T data) {
        return ResponseEntity.ok(ApiResponse.updated(data));
    }

    /**
     * Deleted response
     */
    protected ResponseEntity<ApiResponse<Void>> deleted() {
        return ResponseEntity.ok(ApiResponse.deleted());
    }

    /**
     * Not found response
     */
    protected <T> ResponseEntity<ApiResponse<T>> notFound(String message) {
        log.warn("Resource not found: {}", message);
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(message));
    }

    /**
     * Unauthorized response
     */
    protected <T> ResponseEntity<ApiResponse<T>> unauthorized(String message) {
        log.warn("Unauthorized: {}", message);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponse.error(message));
    }

    /**
     * Forbidden response
     */
    protected <T> ResponseEntity<ApiResponse<T>> forbidden(String message) {
        log.warn("Forbidden: {}", message);
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error(message));
    }

    /**
     * Handle exception
     */
    protected <T> ResponseEntity<ApiResponse<T>> handleException(Exception e) {
        log.error("Exception occurred: {}", e.getMessage(), e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Internal server error: " + e.getMessage()));
    }

    /**
     * Validate pagination parameters
     */
    protected void validatePagination(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }
    }

    /**
     * Check if entity exists, throw ResourceNotFoundException if not
     */
    protected void checkExists(boolean exists, String entityName, Long id) {
        if (!exists) {
            throw new ResourceNotFoundException(entityName + " with id " + id + " not found");
        }
    }

    /**
     * Check if entity is null, throw ResourceNotFoundException if null
     */
    protected <T> T checkNotNull(T entity, String entityName, Long id) {
        if (entity == null) {
            throw new ResourceNotFoundException(entityName + " with id " + id + " not found");
        }
        return entity;
    }
}
