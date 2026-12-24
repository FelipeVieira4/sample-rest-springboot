package com.course.restSpring.repository;

import com.course.restSpring.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  StudentRepository extends JpaRepository<StudentModel, Long> {}
