package com.example.sesson3.controller;

import com.example.sesson3.model.dto.request.StudentCreateRequest;
import com.example.sesson3.model.dto.response.ApiResponse;
import com.example.sesson3.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/Students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody StudentCreateRequest request){

        studentService.createStudent(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Create student successfully",
                        null,
                        null,
                        HttpStatus.OK
                )
        );
    }
}
