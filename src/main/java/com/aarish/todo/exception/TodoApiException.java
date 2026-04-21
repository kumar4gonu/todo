package com.aarish.todo.exception;


import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public class TodoApiException extends RuntimeException{
    private HttpStatus statusCode;
    private String message;
}
