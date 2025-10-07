package com.jobPortal.jobPortal.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class InvalidUserDataException extends RuntimeException{
    public InvalidUserDataException(String m){super(m);}
}
