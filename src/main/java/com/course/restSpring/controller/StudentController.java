package com.course.restSpring.controller;

import com.course.restSpring.exceptions.ErroValidacaoException;
import com.course.restSpring.model.StudentModel;
import com.course.restSpring.repository.StudentRepository;
import com.course.restSpring.service.StudentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentService studentService;
    private final StudentRepository studentRepository;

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

    @GetMapping("/getList")
    public ResponseEntity<List<StudentModel>> getListaStudents(){
        return ResponseEntity.ok(studentRepository.findAll());
    }
    
    @GetMapping("/get/{id}")
    public ResponseEntity<StudentModel> getStudentsById(@PathVariable Long id){
        var student = studentRepository.findById(id).orElseThrow(
            () -> new ErroValidacaoException("Estudante com o ID (" + id + ") não encontrado no sistema!")
        );

        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStudents(@PathVariable Long id){
        studentService.delete(id);

        return ResponseEntity.status(HttpStatusCode.valueOf(HttpStatus.OK.value())).build();
    }
}