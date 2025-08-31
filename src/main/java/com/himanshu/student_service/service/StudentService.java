package com.himanshu.student_service.service;

import com.himanshu.student_service.entity.Student;
import com.himanshu.student_service.model.request.StudentRequest;

import java.util.List;
import java.util.Map;

public interface StudentService {
     Map<String, String> save(StudentRequest request);
     List<Student> getAll();
     Map<String, String> update(Long id, StudentRequest request);
     Map<String, String> delete(Long id);
}
