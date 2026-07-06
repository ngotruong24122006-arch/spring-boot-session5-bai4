package com.example.sesson3.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ApiResponse<T> {
    private boolean susses;
    private String message;
    private T data;
    private ApiError<T> error;
    private HttpStatus httpStatus;
}
