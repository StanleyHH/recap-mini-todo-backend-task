package de.neuefische.todobackend.todo.services;

import de.neuefische.todobackend.todo.model.todo.NewTodo;
import de.neuefische.todobackend.todo.model.todo.Todo;
import de.neuefische.todobackend.todo.model.todo.UpdateTodo;
import de.neuefische.todobackend.todo.repositories.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TodoService {

    private final TodoRepository todoRepository;
    private final ChatGPTService chatGPTService;
    private final IdService idService;

    public TodoService(TodoRepository todoRepository, ChatGPTService chatGPTService, IdService idService) {
        this.todoRepository = todoRepository;
        this.chatGPTService = chatGPTService;
        this.idService = idService;
    }

    public List<Todo> findAllTodos() {
        return todoRepository.findAll();
    }

    public Todo addTodo(NewTodo newTodo) {
        String id = idService.randomId();
        String correctedDescription = chatGPTService.correctGrammar(newTodo.description());
        Todo todoToSave = new Todo(id, correctedDescription, newTodo.status());
        return todoRepository.save(todoToSave);
    }

    public Todo updateTodo(UpdateTodo todo, String id) {
        Todo todoToUpdate = new Todo(id, todo.description(), todo.status());

        return todoRepository.save(todoToUpdate);
    }

    public Todo findTodoById(String id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Todo with id: " + id + " not found!"));
    }

    public void deleteTodo(String id) {
        todoRepository.deleteById(id);
    }
}
