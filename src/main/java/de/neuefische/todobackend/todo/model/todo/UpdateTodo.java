package de.neuefische.todobackend.todo.model.todo;

public record UpdateTodo(
        String description,
        TodoStatus status
) {
}
