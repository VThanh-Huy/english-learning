package com.example.english_learning.common;

import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(ApiExceptionHandler.class);

    // Lỗi kiểm tra DTO tại Controller.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(
            MethodArgumentNotValidException exception
    ) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error -> fieldErrors.putIfAbsent(
                        error.getField(),
                        error.getDefaultMessage() == null
                                ? "Giá trị không hợp lệ"
                                : error.getDefaultMessage()
                ));

        return ResponseEntity.badRequest().body(
                new ApiError(
                        400,
                        "Dữ liệu không hợp lệ",
                        fieldErrors
                )
        );
    }

    // Lỗi kiểm tra tham số tại Service có @Validated.
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleServiceValidation(
            ConstraintViolationException exception
    ) {
        return ResponseEntity.badRequest().body(
                new ApiError(
                        400,
                        "Dữ liệu không hợp lệ",
                        Map.of()
                )
        );
    }

    // Lỗi chủ động từ AuthService: email trùng, mật khẩu quá dài...
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiError> handleResponseStatus(
            ResponseStatusException exception
    ) {
        String message = exception.getReason() == null
                ? "Yêu cầu không hợp lệ"
                : exception.getReason();

        return ResponseEntity
                .status(exception.getStatusCode())
                .headers(exception.getHeaders())
                .body(new ApiError(
                        exception.getStatusCode().value(),
                        message,
                        Map.of()
                ));
    }

    // JSON sai cú pháp, sai kiểu dữ liệu hoặc thiếu nội dung.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleUnreadableBody(
            HttpMessageNotReadableException exception
    ) {
        return ResponseEntity.badRequest().body(
                new ApiError(
                        400,
                        "Nội dung JSON không hợp lệ hoặc bị thiếu",
                        Map.of()
                )
        );
    }

    // Không đưa thông tin SQL hoặc chi tiết database ra phản hồi.
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ApiError> handleDatabaseError(
            DataAccessException exception
    ) {
        log.error(
                "Database operation failed: {}",
                exception.getClass().getSimpleName()
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError(
                        500,
                        "Không thể xử lý dữ liệu lúc này",
                        Map.of()
                ));
    }
}