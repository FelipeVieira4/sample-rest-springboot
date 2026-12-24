package com.course.restSpring.service;

import com.course.restSpring.exceptions.ErroValidacaoException;
import com.course.restSpring.model.StudentModel;
import com.course.restSpring.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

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

    @Transactional
    public StudentModel patch(Long id, StudentModel patchStudent){
        if (!studentRepository.findById(id).isPresent()) 
            throw new ErroValidacaoException("Estudante com o ID (" + id + ") não encontrado no sistema!");

        if (patchStudent.getName() == null) {
            throw new ErroValidacaoException("Nome do estudante não informado");
        }

        return studentRepository.save(patchStudent);
    }

    @Transactional
    public void delete(Long id){
        if (id==null) 
            throw new ErroValidacaoException("O ID (" + id + ") não encontrado no sistema!");

        var studentDelete = studentRepository.findById(id).orElseThrow(
                () -> new ErroValidacaoException("Estudante com o ID (" + id + ") não encontrado no sistema!")
        );

        studentRepository.delete(studentDelete);
        return;
    }
}