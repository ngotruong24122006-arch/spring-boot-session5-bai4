package com.example.sesson3.controller;

import com.example.sesson3.model.dto.request.CourseCreateRequest;
import com.example.sesson3.model.dto.request.CourseUpdateRequest;
import com.example.sesson3.model.dto.response.ApiResponse;
import com.example.sesson3.model.dto.response.CourseResponse;
import com.example.sesson3.model.dto.response.PageResponse;
import com.example.sesson3.model.entity.Course;
import com.example.sesson3.model.entity.CourseStatus;
import com.example.sesson3.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody CourseCreateRequest request){

        courseService.createCourse(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Create course successfully",
                        null,
                        null,
                        HttpStatus.OK
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request){

        courseService.updateCourse(id,request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Update course successfully",
                        null,
                        null,
                        HttpStatus.OK
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getCourses(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction
    ) {

        PageResponse<CourseResponse> data =
                courseService.getPagedCourses(page, size, sortBy, direction);

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Update course successfully",
                null,
                null,
                HttpStatus.OK
        ));
    }
}
