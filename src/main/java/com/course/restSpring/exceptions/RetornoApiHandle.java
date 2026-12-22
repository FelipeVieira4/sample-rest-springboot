package com.course.restSpring.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class RetornoApiHandle {

    @ExceptionHandler(ErroValidacaoException.class)
    private ResponseEntity<ApiRetornoDTO> retornoErroApi(ErroValidacaoException erroException){
        var status = HttpStatus.BAD_REQUEST.value();

        var apiRetornoDTO = new ApiRetornoDTO(
                status,
                erroException.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(status).body(apiRetornoDTO);
    }
}
