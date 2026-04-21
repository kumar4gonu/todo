package com.aarish.todo.service.impl;


import com.aarish.todo.dto.TodoDto;
import com.aarish.todo.entity.Todo;
import com.aarish.todo.exception.ResourceNotFoundException;
import com.aarish.todo.repository.TodoRepository;
import com.aarish.todo.service.TodoService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public TodoDto addTodo(TodoDto todoDto) {
            //Todo todo = TodoMapper.mapToTodo(todoDto);
        Todo todo = modelMapper.map(todoDto, Todo.class);
            Todo todoSave = todoRepository.save(todo);

        //return TodoMapper.mapToDto(todoSave);
        return modelMapper.map(todoSave, TodoDto.class);
    }

    @Override
    public TodoDto getById(Long id) {

        Todo todo = todoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("To do is not exist for given id" + id)
        );
        return modelMapper.map(todo, TodoDto.class);
    }

    @Override
    public List<TodoDto> getAllTodo() {

        List<Todo> todoList = todoRepository.findAll();

        return todoList.stream().map(todo -> modelMapper.map(todo, TodoDto.class)).collect(Collectors.toList());
    }

    @Override
    public TodoDto updateTodo(Long id, TodoDto todoDto) {

        Todo todo = todoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("To do not exist given id" + id)
        );

        todo.setCompleted(todoDto.isCompleted());
        todo.setDescription(todoDto.getDescription());
        todo.setTitle(todoDto.getTitle());

        Todo saveTodo = todoRepository.save(todo);

        return modelMapper.map(saveTodo, TodoDto.class);
    }

    @Override
    public void deleteTodo(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Given todo id is not exist " + id)
        );

        todoRepository.deleteById(id);
    }

    @Override
    public TodoDto completeTodo(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Given todo id is not exist " + id)
        );

        todo.setCompleted(Boolean.TRUE);

       Todo updateTodo =  todoRepository.save(todo);

        return modelMapper.map(updateTodo, TodoDto.class);
    }

    @Override
    public TodoDto inCompleteTodo(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Given todo id is not exist " + id)
        );

        todo.setCompleted(Boolean.FALSE);

        Todo updateTodo =  todoRepository.save(todo);

        return modelMapper.map(updateTodo, TodoDto.class);
    }


}
