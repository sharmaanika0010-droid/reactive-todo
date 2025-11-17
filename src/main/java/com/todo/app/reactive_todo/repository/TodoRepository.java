package com.todo.app.reactivetodo.repository;

import com.todo.app.reactive_todo.model.Todo;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TodoRepository {

    private static final Map<String, Todo> todoMap = new ConcurrentHashMap<>();

    static {
        todoMap.put("1", new Todo("1", "Buy Milk", false));
        todoMap.put("2", new Todo("2", "Complete Assignment", true));
        todoMap.put("3", new Todo("3", "Call Friend", false));
    }

    // get all todos (Flux)
    public Flux<Todo> findAll() {
        return Flux.fromIterable(todoMap.values());
    }

    // get single todo by id (Mono)
    public Mono<Todo> findById(String id) {
        return Mono.justOrEmpty(todoMap.get(id));
    }
}
