package com.cts.service;

import com.cts.model.Student;
import com.cts.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class StudentService {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public synchronized Student addStudent(Student student) {
        validateStudent(student);

        if (studentRepository.existsByEmailIgnoreCase(student.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email address already exists");
        }

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public void deleteStudent(Long id) {
        getStudentById(id);
        studentRepository.deleteById(id);
    }

    private void validateStudent(Student student) {
        if (student == null || student.getName() == null
                || student.getName().length() < 3 || student.getName().length() > 30) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Student name must contain 3 to 30 characters");
        }

        if (student.getAge() == null || student.getAge() < 18 || student.getAge() > 60) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Student age must be between 18 and 60");
        }

        if (student.getEmail() == null || !EMAIL_PATTERN.matcher(student.getEmail()).matches()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "A valid student email address is required");
        }
    }
}
