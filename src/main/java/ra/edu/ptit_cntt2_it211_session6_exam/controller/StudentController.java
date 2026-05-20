package ra.edu.ptit_cntt2_it211_session6_exam.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session6_exam.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session6_exam.model.entity.Student;
import ra.edu.ptit_cntt2_it211_session6_exam.service.StudentService;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Student>>> getStudents(){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sinh viên thành công",
                studentService.getStudents(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<ApiDataResponse<Student>> getStudentById(@PathVariable Long studentId){
        try{
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Lấy danh sách sinh viên thành công",
                    studentService.getStudentById(studentId),
                    HttpStatus.OK
            ), HttpStatus.OK);
        }catch (NoSuchElementException e){
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Student>> insertStudent(@RequestBody Student student){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới sinh viên thành công",
                studentService.insertStudent(student),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<ApiDataResponse<Student>> putStudent(@PathVariable Long studentId, @RequestBody Student student){
        try{
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật sinh viên có ID " + studentId + " thành công",
                    studentService.putStudent(studentId, student),
                    HttpStatus.OK
            ), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }

    }

    @PatchMapping("/{studentId}")
    public ResponseEntity<ApiDataResponse<Student>> patchStudent(@PathVariable Long studentId, @RequestBody Student student){
        try{
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật sinh viên có ID " + studentId + " thành công",
                    studentService.patchStudent(studentId, student),
                    HttpStatus.OK
            ), HttpStatus.OK);
        }catch (NoSuchElementException e){
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    student,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }

    }

    @DeleteMapping("/{studentId}")
    public void deleteStudent(@PathVariable Long studentId){
        studentService.deleteStudent(studentId);
    }
}
