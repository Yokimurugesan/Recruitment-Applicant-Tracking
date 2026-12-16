package com.assignment.student.controller;

import com.assignment.student.dto.StudentPatchRequest;
import com.assignment.student.dto.StudentRequest;
import com.assignment.student.dto.StudentResponse;
import com.assignment.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Students", description = "Operations for managing student records")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @Operation(summary = "Create student", description = "Creates a student. Email must be unique.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Student created",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = "{\"id\":1,\"name\":\"Arun Kumar\",\"email\":\"arun@example.com\",\"age\":21,\"department\":\"Computer Science\"}"))),
            @ApiResponse(responseCode = "400", description = "Validation failed",
                    content = @Content(mediaType = "application/problem+json")),
            @ApiResponse(responseCode = "409", description = "Email already exists",
                    content = @Content(mediaType = "application/problem+json"))
    })
    public ResponseEntity<StudentResponse> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Student details",
                    content = @Content(examples = @ExampleObject(value = "{\"name\":\"Arun Kumar\",\"email\":\"arun@example.com\",\"age\":21,\"department\":\"Computer Science\"}")))
            @Valid @RequestBody StudentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(request));
    }

    @GetMapping
    @Operation(summary = "Get all students", description = "Returns all student records.")
    @ApiResponse(responseCode = "200", description = "Student list returned")
    public List<StudentResponse> findAll() {
        return studentService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID", description = "Returns one student using its ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student found"),
            @ApiResponse(responseCode = "404", description = "Student not found",
                    content = @Content(mediaType = "application/problem+json"))
    })
    public StudentResponse findById(@PathVariable Long id) {
        return studentService.findById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Replace student", description = "Replaces all editable fields of an existing student.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student replaced"),
            @ApiResponse(responseCode = "400", description = "Validation failed",
                    content = @Content(mediaType = "application/problem+json")),
            @ApiResponse(responseCode = "404", description = "Student not found",
                    content = @Content(mediaType = "application/problem+json")),
            @ApiResponse(responseCode = "409", description = "Email already exists",
                    content = @Content(mediaType = "application/problem+json"))
    })
    public StudentResponse replace(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        return studentService.replace(id, request);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Partially update student", description = "Updates only the supplied non-null fields.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student partially updated"),
            @ApiResponse(responseCode = "400", description = "Validation failed",
                    content = @Content(mediaType = "application/problem+json")),
            @ApiResponse(responseCode = "404", description = "Student not found",
                    content = @Content(mediaType = "application/problem+json")),
            @ApiResponse(responseCode = "409", description = "Email already exists",
                    content = @Content(mediaType = "application/problem+json"))
    })
    public StudentResponse patch(@PathVariable Long id, @Valid @RequestBody StudentPatchRequest request) {
        return studentService.patch(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete student", description = "Deletes the student with the supplied ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Student deleted"),
            @ApiResponse(responseCode = "404", description = "Student not found",
                    content = @Content(mediaType = "application/problem+json"))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
