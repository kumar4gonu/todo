package com.aarish.todo.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TodoExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public TodoErrorResponse handlerTodoNotFound(ResourceNotFoundException en){
        return new TodoErrorResponse(en.getMessage(), HttpStatus.NOT_FOUND.toString());
    }
}
