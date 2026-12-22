    package com.course.restSpring.exceptions;

    import java.time.LocalDateTime;

    public record ApiRetornoDTO(
            int status,
            String message,
            LocalDateTime dataHoraErro
    ) {}
