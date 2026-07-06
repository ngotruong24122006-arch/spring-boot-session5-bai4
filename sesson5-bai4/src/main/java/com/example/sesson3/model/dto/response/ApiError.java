package com.example.sesson3.model.dto.response;


import java.time.LocalDate;

public class ApiError<T> {
    private LocalDate timestamp;
    private String path;
    private T errors;
}
