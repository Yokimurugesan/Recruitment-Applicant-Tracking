package com.assignment.student.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students", uniqueConstraints =
        @UniqueConstraint(name = "uk_students_email", columnNames = "email"))
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 150, unique = true)
    private String email;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false, length = 80)
    private String department;

    protected Student() {
    }

    public Student(String name, String email, Integer age, String department) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.department = department;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
    public String getDepartment() { return department; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setAge(Integer age) { this.age = age; }
    public void setDepartment(String department) { this.department = department; }
}
