package com.cts.repository;

import com.cts.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {
    private final List<Student> students = new ArrayList<>();
    private long nextId = 1L;

    public synchronized Student save(Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    public synchronized List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public synchronized Optional<Student> findById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    public synchronized boolean existsByEmailIgnoreCase(String email) {
        return students.stream()
                .anyMatch(student -> student.getEmail().equalsIgnoreCase(email));
    }

    public synchronized void deleteById(Long id) {
        students.removeIf(student -> student.getId().equals(id));
    }

    public synchronized void clear() {
        students.clear();
        nextId = 1L;
    }
}
