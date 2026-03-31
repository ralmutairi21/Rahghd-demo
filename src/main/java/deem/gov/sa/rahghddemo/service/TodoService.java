package deem.gov.sa.rahghddemo.service;

import deem.gov.sa.rahghddemo.model.Todo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    public List<Todo> getTodos() {
        return new ArrayList<>();
    }

    public List<Todo> saveTodo(Todo todo) {
        List<Todo> todos = new ArrayList<>();
        todos.add(todo);
        return todos;
    }
}
