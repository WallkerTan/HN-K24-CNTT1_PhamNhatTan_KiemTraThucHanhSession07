package com.example.java_web_service_20_5_2026.service.impl;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.java_web_service_20_5_2026.model.entity.Student;
import com.example.java_web_service_20_5_2026.repository.StudentRepository;
import com.example.java_web_service_20_5_2026.service.StudentService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<Student> getStudents() {
        return studentRepository.findAll();
    }


    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Page<Student> getStudentContains(Integer page, Integer pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return studentRepository.findAll(pageable);
    }

    @Override
    public Student addStudent(Student student) {
        if (student == null) {
            return null;
        }
        studentRepository.save(student);
        return student;
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student s = getStudentById(id);
        if (s == null) {
            return null;
        }
        studentRepository.save(student);
        return student;
    }

    @Override
    public Boolean deleteStudent(Long id) {
        Student s = getStudentById(id);
        if (s == null)
            return false;
        studentRepository.delete(s);
        return true;
    }

    @Override
    public Page<Student> findByFullnameContains(String fullname, Integer page, Integer pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return studentRepository.findByFullnameContains(fullname, pageable);
    }
}
