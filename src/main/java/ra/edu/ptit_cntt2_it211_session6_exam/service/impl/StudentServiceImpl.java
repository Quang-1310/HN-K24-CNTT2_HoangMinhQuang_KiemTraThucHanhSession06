package ra.edu.ptit_cntt2_it211_session6_exam.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session6_exam.model.entity.Student;
import ra.edu.ptit_cntt2_it211_session6_exam.repository.StudentRepository;
import ra.edu.ptit_cntt2_it211_session6_exam.service.StudentService;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    @Override
    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long studentId) {
        return studentRepository.findById(studentId).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sinh viên có ID " + studentId));
    }

    @Override
    public Student insertStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student putStudent(Long studentId, Student student) {
        studentRepository.findById(studentId).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sinh viên có ID " + studentId));
        student.setStudentId(studentId);
        studentRepository.save(student);
        return null;
    }

    @Override
    public Student patchStudent(Long studentId, Student student) {
        Student exitingStudent = studentRepository.findById(studentId).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sinh viên có ID " + studentId));
        if (student.getFullName() != null && !student.getFullName().trim().isEmpty()) {
            exitingStudent.setFullName(student.getFullName());
        }

        if (student.getEmail() != null && !student.getEmail().trim().isEmpty()) {
            exitingStudent.setEmail(student.getEmail());
        }

        if(student.getGpa() > 0){
            exitingStudent.setGpa(student.getGpa());
        }
        return studentRepository.save(exitingStudent);
    }

    @Override
    public void deleteStudent(Long studentId) {
        studentRepository.findById(studentId).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sinh viên có ID " + studentId));
        studentRepository.deleteById(studentId);
    }
}
