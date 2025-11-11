package de.neuefische.todobackend.todo.model.openAi;

/**
 * {
 *   "message": {
 *      "role": "assistant",
 *      "content": "Hello! How can I assist you today?",
 *   }
 * }
 */
public record OpenAiChoice(
        OpenAiMessage message
) {
}
