package com.aarish.todo.controller;


import com.aarish.todo.dto.TodoDto;
import com.aarish.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/todo")
@CrossOrigin(origins = "http://localhost:3000")
public class TodoController {

   @Autowired
   private TodoService todoService;

//    public TodoController(TodoService todoService) {
//        this.todoService = todoService;
//    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TodoDto> addTodo(@RequestBody TodoDto todoDto){
        TodoDto todoRes = todoService.addTodo(todoDto);
        return new ResponseEntity<>(todoRes, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<TodoDto> getTodoById(@PathVariable ("id") Long todoId) {
        TodoDto todoDto = todoService.getById(todoId);
        return new ResponseEntity<>(todoDto, HttpStatus.OK);
    }


    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping
    public ResponseEntity<List<TodoDto>> getAllTodo(){
        List<TodoDto> todoDtos = todoService.getAllTodo();

        return ResponseEntity.ok(todoDtos);
    }

    @PutMapping("{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<TodoDto> updateTodo(@PathVariable ("id") Long todoId, @RequestBody TodoDto todoDto){
        TodoDto updatedTodo = todoService.updateTodo(todoId, todoDto);

        return new ResponseEntity<>(updatedTodo, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteTodo(@PathVariable ("id") Long todoId){
        todoService.deleteTodo(todoId);
        return new ResponseEntity<>("To do is deleted successfully.", HttpStatus.OK);
    }

    @PatchMapping("{id}/complete")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<TodoDto> completeTodo(@PathVariable ("id") Long todoId){
        TodoDto todoDto = todoService.completeTodo(todoId);

        return new ResponseEntity<>(todoDto, HttpStatus.OK);
    }


    @PatchMapping("{id}/in-complete")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<TodoDto> inCompleteTodo(@PathVariable ("id") Long todoId){
        TodoDto todoDto = todoService.inCompleteTodo(todoId);

        return new ResponseEntity<>(todoDto, HttpStatus.OK);
    }

}
