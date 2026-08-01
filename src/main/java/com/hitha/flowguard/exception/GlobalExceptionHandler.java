package com.hitha.flowguard.exception;

import com.hitha.flowguard.common.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Object>> handleRuntime(RuntimeException ex){

        return ResponseEntity.badRequest().body(

                ApiResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .data(null)
                        .build()

        );

    }

    @ExceptionHandler(Exception.class)
public ResponseEntity<ApiResponse<Object>> handleException(Exception ex){

    ex.printStackTrace();   // <-- ADD THIS

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(

            ApiResponse.builder()
                    .success(false)
                    .message(ex.getMessage())    // <-- CHANGE THIS
                    .data(null)
                    .build()

    );

}

}