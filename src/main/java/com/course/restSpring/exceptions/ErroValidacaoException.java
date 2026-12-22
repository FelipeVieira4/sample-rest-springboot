package com.course.restSpring.exceptions;

public class ErroValidacaoException extends RuntimeException{
    public ErroValidacaoException(String message) {
        super(message);
    }

    public ErroValidacaoException(String message, Throwable cause) {
        super(message, cause);
    }

    public ErroValidacaoException(Throwable cause) {
        super(cause);
    }

    public ErroValidacaoException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
