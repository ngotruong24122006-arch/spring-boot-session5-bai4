package com.example.sesson3.controller;

import com.example.sesson3.model.dto.request.EnrollmentRequest;
import com.example.sesson3.model.dto.response.ApiResponse;
import com.example.sesson3.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enroll(
            @RequestBody EnrollmentRequest request){

        enrollmentService.enrollStudent(
                request.getStudentId(),
                request.getCourseId()
        );

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Enroll successfully",
                        null,
                        null,
                        HttpStatus.OK
                )
        );
    }
}
