package deem.gov.sa.rahghddemo.controller;

import deem.gov.sa.rahghddemo.model.Todo;
import deem.gov.sa.rahghddemo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/todo")
@RequiredArgsConstructor
public class TodoController {
    private final TodoService todoService;

    @GetMapping()
    public List<Todo> getTodos(){
       return todoService.getTodos();
    }

    @PostMapping
    public List<Todo> saveTodo(@RequestBody Todo todo){
        return todoService.saveTodo(todo);
    }
}
