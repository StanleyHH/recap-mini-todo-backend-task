package de.neuefische.todobackend.todo.model.todo;

public record NewTodo(
        String description,
        TodoStatus status
) {
}
