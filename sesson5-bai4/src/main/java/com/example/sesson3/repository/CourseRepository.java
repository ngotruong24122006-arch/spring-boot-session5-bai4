package com.example.sesson3.repository;

import com.example.sesson3.model.dto.response.CourseResponse;
import com.example.sesson3.model.entity.Course;
import com.example.sesson3.model.entity.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course,Long> {
    @Query("SELECT c FROM Course c WHERE c.status = :status")
    Page<Course> findAllByStatus(
            @Param("status") CourseStatus status,
            Pageable pageable
    );

    @Query("""
    SELECT new com.example.sesson3.model.dto.response.CourseResponse(
        c.id,
        c.title,
        c.status
    )
    FROM Course c
    """)
    Page<CourseResponse> findAllProjected(Pageable pageable);
}
