package com.himanshu.student_service.service;

import com.himanshu.student_service.entity.Student;
import com.himanshu.student_service.model.request.StudentRequest;
import com.himanshu.student_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;
    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @Override
    public Map<String , String> save(StudentRequest request){
        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setAge(request.getAge());
        studentRepository.save(student);
        return Map.of(
                "message", "Student Saved"
        );
    }
    @Override
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @Override
    public Map<String, String> update(Long id, StudentRequest request) {
        Optional<Student> studentOpt = studentRepository.findById(id);
        if (((Optional<?>) studentOpt).isEmpty()) {
            throw new RuntimeException("Student not found with id: " + id);
        }

        Student student = studentOpt.get();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setAge(request.getAge());

        studentRepository.save(student);
        return Map.of("message", "Student Updated Successfully");
    }

    @Override
    public Map<String, String> delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
        return Map.of("message", "Student Deleted Successfully");
    }
}
