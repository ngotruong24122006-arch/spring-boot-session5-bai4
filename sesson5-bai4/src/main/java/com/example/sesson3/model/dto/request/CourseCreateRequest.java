package com.example.sesson3.model.dto.request;

import com.example.sesson3.model.entity.CourseStatus;
import lombok.Data;

@Data
public class CourseCreateRequest {

    private String title;

    private CourseStatus status;

    private Long instructorId;

}
