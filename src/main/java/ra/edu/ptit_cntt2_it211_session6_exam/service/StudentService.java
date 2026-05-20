package ra.edu.ptit_cntt2_it211_session6_exam.service;

import ra.edu.ptit_cntt2_it211_session6_exam.model.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> getStudents();
    Student getStudentById(Long studentId);
    Student insertStudent(Student student);
    Student putStudent(Long studentId, Student student);
    Student patchStudent(Long studentId, Student student);
    void deleteStudent(Long studentId);
}
