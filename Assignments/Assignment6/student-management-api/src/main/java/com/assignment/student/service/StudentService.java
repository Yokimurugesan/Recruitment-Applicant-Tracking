package com.assignment.student.service;

import com.assignment.student.dto.StudentPatchRequest;
import com.assignment.student.dto.StudentRequest;
import com.assignment.student.dto.StudentResponse;
import com.assignment.student.entity.Student;
import com.assignment.student.exception.DuplicateEmailException;
import com.assignment.student.exception.StudentNotFoundException;
import com.assignment.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponse create(StudentRequest request) {
        String email = normalizeEmail(request.email());
        if (studentRepository.existsByEmail(email)) {
            throw new DuplicateEmailException(email);
        }

        Student student = new Student(
                request.name().trim(), email, request.age(), request.department().trim());
        return toResponse(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(Long id) {
        return toResponse(getStudent(id));
    }

    public StudentResponse replace(Long id, StudentRequest request) {
        Student student = getStudent(id);
        String email = normalizeEmail(request.email());
        if (studentRepository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateEmailException(email);
        }

        student.setName(request.name().trim());
        student.setEmail(email);
        student.setAge(request.age());
        student.setDepartment(request.department().trim());
        return toResponse(studentRepository.save(student));
    }

    public StudentResponse patch(Long id, StudentPatchRequest request) {
        Student student = getStudent(id);

        if (request.name() != null) student.setName(request.name().trim());

        if (request.email() != null) {
            String email = normalizeEmail(request.email());
            if (studentRepository.existsByEmailAndIdNot(email, id)) {
                throw new DuplicateEmailException(email);
            }
            student.setEmail(email);
        }

        if (request.age() != null) student.setAge(request.age());
        if (request.department() != null) student.setDepartment(request.department().trim());

        return toResponse(studentRepository.save(student));
    }

    public void delete(Long id) {
        studentRepository.delete(getStudent(id));
    }

    private Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(student.getId(), student.getName(),
                student.getEmail(), student.getAge(), student.getDepartment());
    }
}
