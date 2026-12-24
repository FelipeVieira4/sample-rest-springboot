package com.course.restSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.restSpring.entity.Student;

public interface  StudentRepository extends JpaRepository<Student, Long> {}
