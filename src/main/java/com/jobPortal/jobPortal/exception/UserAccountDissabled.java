package com.jobPortal.jobPortal.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
public class UserAccountDissabled extends RuntimeException{
    public UserAccountDissabled(String message){
        super(message);
    }
}
