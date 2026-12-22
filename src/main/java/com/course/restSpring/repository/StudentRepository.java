package com.course.restSpring.repository;

import com.course.restSpring.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  StudentRepository extends JpaRepository<StudentModel, Long> {}
