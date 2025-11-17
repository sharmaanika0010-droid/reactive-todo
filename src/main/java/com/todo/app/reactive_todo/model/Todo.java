package com.todo.app.reactive_todo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Todo {
    private String id;
    private String title;
    private boolean completed;
}
