package com.springproject.springdemorestmvc.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

// Global Exception Handling for Controller
// TODO Uncomment all comments w/ annotations '@' when you remove the ResponseStatus of the NotFoundException
//@ControllerAdvice
public class ExceptionController {

//    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity handleNotFoundException() {
        return ResponseEntity.notFound().build();
    }

}
