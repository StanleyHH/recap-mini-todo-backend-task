package de.neuefische.todobackend.todo.model.todo;

public record Todo(
        String id,
        String description,
        TodoStatus status
) {
}
