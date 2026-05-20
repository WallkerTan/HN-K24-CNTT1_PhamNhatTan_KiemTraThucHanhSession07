package com.example.java_web_service_20_5_2026.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.java_web_service_20_5_2026.model.dto.reponse.ApiDataRepo;
import com.example.java_web_service_20_5_2026.model.entity.Student;
import com.example.java_web_service_20_5_2026.service.StudentService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    @Value("${pageSize}")
    private Integer pageSize;

    // lấy hết
    @GetMapping
    public ResponseEntity<ApiDataRepo<List<Student>>> getStudents() {
        return new ResponseEntity<>(new ApiDataRepo<>(true, "lấy dữ liệu thành công",
                studentService.getStudents(), HttpStatus.OK), HttpStatus.OK);
    }

    // lấy theo id
    @GetMapping("/{id}")
    public ResponseEntity<ApiDataRepo<Student>> getStudent(@PathVariable("id") Long id) {
        return new ResponseEntity<>(new ApiDataRepo<>(true, "lấy student " + id + " thành công",
                studentService.getStudentById(id), HttpStatus.OK), HttpStatus.OK);
    }

    // lấy + phân trang
    @GetMapping("pagination")
    public ResponseEntity<ApiDataRepo<Page<Student>>> getStudentsContains(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "${pageSize}") Integer pageSize) {
        return new ResponseEntity<>(
                new ApiDataRepo<>(true, "lấy trang " + page + "thành công",
                        studentService.getStudentContains(page, pageSize), HttpStatus.OK),
                HttpStatus.OK);
    }

    // thêm
    @PostMapping
    public ResponseEntity<ApiDataRepo<Student>> addStudent(@RequestBody Student student) {

        return new ResponseEntity<>(new ApiDataRepo<>(true, "them moi thanh cong",
                studentService.addStudent(student), HttpStatus.CREATED), HttpStatus.CREATED);
    }

    // sửa
    @PutMapping("/{id}")
    public ResponseEntity<ApiDataRepo<Student>> addStudent(@PathVariable("id") Long id,
            @RequestBody Student student) {

        return new ResponseEntity<>(new ApiDataRepo<>(true, "cap nhat thanh cong",
                studentService.updateStudent(id, student), HttpStatus.OK), HttpStatus.OK);
    }

    // xóa
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataRepo<Boolean>> deleteStudent(@PathVariable("id") Long id) {

        return new ResponseEntity<>(new ApiDataRepo<>(true, "xoa thanh cong",
                studentService.deleteStudent(id), HttpStatus.NO_CONTENT), HttpStatus.NO_CONTENT);
    }

    // tìm + phân trang
    @GetMapping("/find")
    public ResponseEntity<ApiDataRepo<Page<Student>>> findByFullnameContains(
            @RequestParam(defaultValue = "") String fullname,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "${pageSize}") Integer pageSize) {

        return new ResponseEntity<>(new ApiDataRepo<>(true, "Lay trang " + page + "thanh con",
                studentService.findByFullnameContains(fullname, page, pageSize), HttpStatus.OK),
                HttpStatus.OK);
    }

}
