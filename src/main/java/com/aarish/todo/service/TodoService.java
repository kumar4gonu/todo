package com.aarish.todo.service;

import com.aarish.todo.dto.TodoDto;
import com.aarish.todo.exception.ResourceNotFoundException;

import java.util.List;

public interface TodoService {

    TodoDto addTodo(TodoDto todoDto);

    TodoDto getById(Long id);

    List<TodoDto> getAllTodo();

    TodoDto updateTodo(Long id, TodoDto todoDto);

    void deleteTodo(Long id);

    TodoDto completeTodo(Long id);

    TodoDto inCompleteTodo(Long id);

}
