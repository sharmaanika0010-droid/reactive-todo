package com.todo.app.reactive_todo;

import com.todo.app.reactive_todo.model.Todo;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class TodoHandler {

    public Mono<ServerResponse> getAllTodos(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(List.of(
                        new Todo("1", "Learn WebFlux", false),
                        new Todo("2", "Create Reactive App", true)
                ));
    }
}
