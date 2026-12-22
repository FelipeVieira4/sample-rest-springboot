package com.course.restSpring.service;

import com.course.restSpring.exceptions.ErroValidacaoException;
import com.course.restSpring.model.StudentModel;
import com.course.restSpring.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Transactional
    public StudentModel save(StudentModel newStudent){
        if (newStudent.getName().isBlank()) {
            throw new ErroValidacaoException("Nome do estudante não informado");
        }

        return studentRepository.save(newStudent);
    }
}
