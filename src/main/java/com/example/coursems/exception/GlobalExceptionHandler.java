package com.example.coursems.exception;

import com.example.coursems.dto.response.FieldErrorResponse;
import com.example.coursems.entity.enums.Role;
import com.example.coursems.utils.SecurityUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.coursems.dto.response.ApiResponse;
import com.example.coursems.exception.exceptions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 403 ACCESS DENIED: Controller
    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ApiResponse<Object>> handleAccessDeniedException(
            AuthorizationDeniedException ex
    ) {
        Role role = SecurityUtils.getCurrentUserRole();
        List<FieldErrorResponse> errors = List.of(
                new FieldErrorResponse("Role", role+" không phù hợp để truy cập")
        );

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error(403, errors, "Quyền truy cập không phù hợp"));
    }

    // 403 ACCESS DENIED: Service-logic
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Object>> handleAccessDeniedException1(
            AccessDeniedException ex
    ) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error(403, ex.getMessage(), "Quyền truy cập không phù hợp"));
    }

    // 404 NOT FOUND
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponse<Object> handleNotFound(ResourceNotFoundException ex) {
        return ApiResponse.error(404, ex.getMessage(), "Không tìm thấy dữ liệu");
    }

    // 409 DUPLICATE
    @ExceptionHandler(DuplicateResourceException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiResponse<Object> handleDuplicate(DuplicateResourceException ex) {
        return ApiResponse.error(409, ex.getMessage(), "Dữ liệu đã tồn tại");
    }

    // 400 BAD REQUEST: Bad type input
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Object> handleInvalidJson(HttpMessageNotReadableException ex) {
        String message = "JSON không hợp lệ";
        Object errors = ex.getMessage();
        if (ex.getMessage().contains("Cannot deserialize value")) {
            message = "Dữ liệu không hợp lệ";
            errors = "Giá trị enum không hợp lệ";
        }
        return ApiResponse.error(400, errors, message);
    }

    // 400 BAD REQUEST: Invalid Field
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Object> handleValidation(MethodArgumentNotValidException ex) {
        List<FieldErrorResponse> errors = new ArrayList<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.add(new FieldErrorResponse(
                        error.getField(),
                        error.getDefaultMessage()
                ))
        );
        return ApiResponse.error(400, errors, "Dữ liệu không hợp lệ");
    }

    // 400 BAD REQUEST
    @ExceptionHandler(BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Object> handleBadRequest(BadRequestException ex) {
        return ApiResponse.error(400, ex.getMessage(), "Yêu cầu không hợp lệ");
    }

    // 400 BAD REQUEST
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Object> handleBadRequest(HttpRequestMethodNotSupportedException ex) {
        return ApiResponse.error(400, null, "Cần xem lại phương thức và endPoint");
    }

    // 500 OUT OF WAYS
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<Object> handleException(Exception ex) {
        log.error("Lỗi hệ thống: ", ex);
        return ApiResponse.error(500, null, "Lỗi hệ thống");
    }
}