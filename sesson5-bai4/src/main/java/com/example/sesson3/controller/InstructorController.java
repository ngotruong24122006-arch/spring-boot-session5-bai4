package com.example.sesson3.controller;

import com.example.sesson3.model.dto.request.InstructorCreateRequest;
import com.example.sesson3.model.dto.response.ApiResponse;
import com.example.sesson3.model.entity.Instructor;
import com.example.sesson3.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @GetMapping
    public List<Instructor> getAll() {
        return instructorService.findAllInstructors();
    }

    @GetMapping("/{id}")
    public Instructor getById(@PathVariable Long id) {
        return instructorService.findInstructorById(id);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(@RequestBody InstructorCreateRequest request){

        instructorService.createInstructor(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Create instructor successfully",
                        null,
                        null,
                        HttpStatus.OK
                )
        );
    }
}
