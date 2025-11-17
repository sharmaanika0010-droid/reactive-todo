package com.todo.app.reactive_todo.controller;

import com.todo.app.reactive_todo.model.Todo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class TodoController {

    @GetMapping("/todos")
    public Flux<Todo> getTodos() {
        List<Todo> list = List.of(
                new Todo("1", "Learn WebFlux", false),
                new Todo("2", "Create Reactive App", true)
        );
        return Flux.fromIterable(list);
    }
}
