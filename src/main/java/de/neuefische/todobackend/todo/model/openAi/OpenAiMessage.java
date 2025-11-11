package de.neuefische.todobackend.todo.model.openAi;

/**
 *  {
 *      "role": "developer",
 *      "content": "You are a helpful assistant."
 *  }
 */
public record OpenAiMessage(
        String role,
        String content
) {
}
