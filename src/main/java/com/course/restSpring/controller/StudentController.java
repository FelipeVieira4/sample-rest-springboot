package com.course.restSpring.controller;

import com.course.restSpring.exceptions.ErroValidacaoException;
import com.course.restSpring.model.StudentModel;
import com.course.restSpring.repository.StudentRepository;
import com.course.restSpring.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentService studentService;
    private final StudentRepository studentRepository;

    @Autowired
    public StudentController(StudentService studentService, StudentRepository studentRepository){
        this.studentService = studentService;
        this.studentRepository = studentRepository;
    }

    @PostMapping("/save")
    public ResponseEntity<StudentModel> saveNewStudent(@RequestBody @Valid StudentModel newStudent){
        if (newStudent.getId() != null){
            throw new ErroValidacaoException("Ao salvar novo estudante, não pode ter o ID informado!");
        }

        var retNewStudent = studentService.save(newStudent);

        return ResponseEntity.ok(retNewStudent);
    }

    @PatchMapping("/alter")
    public ResponseEntity<StudentModel> alterStudent(@PathVariable Long id,
                                                     @RequestBody @Valid StudentModel alterStudent){
        var retAlterStudent = studentService.patch(id, alterStudent);

        return ResponseEntity.ok(retAlterStudent);
    }
}