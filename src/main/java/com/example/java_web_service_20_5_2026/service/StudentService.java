package com.example.java_web_service_20_5_2026.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.example.java_web_service_20_5_2026.model.entity.Student;

public interface StudentService {
    //lấy hết
    List<Student> getStudents();
    //lấy+phân trang
    Page<Student> getStudentContains(Integer page,Integer pageSize);

    Student getStudentById(Long id);
    //thêm
    Student addStudent(Student student);
    //sửa
    Student updateStudent(Long id,Student student);
    //xóa
    Boolean deleteStudent(Long id);
    //tìm + phân trang
    Page<Student> findByFullnameContains(String fullname,Integer page,Integer pageSize);
}
