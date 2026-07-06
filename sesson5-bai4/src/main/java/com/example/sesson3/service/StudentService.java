package com.example.sesson3.service;

import com.example.sesson3.model.dto.request.StudentCreateRequest;
import com.example.sesson3.model.entity.Student;
import com.example.sesson3.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public void createStudent(StudentCreateRequest req){

        Student student = new Student();

        student.setName(req.getName());
        student.setEmail(req.getEmail());

        studentRepository.save(student);
    }

}
