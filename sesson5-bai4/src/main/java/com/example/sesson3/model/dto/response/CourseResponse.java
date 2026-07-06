package com.example.sesson3.model.dto.response;

import com.example.sesson3.model.entity.CourseStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseResponse {
    private Long id;
    private String title;
    private CourseStatus status;
}
