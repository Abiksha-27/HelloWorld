package com.example.HelloWorld.service;

import java.util.List;
import com.example.HelloWorld.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.HelloWorld.Entity.Todo;
import com.example.HelloWorld.repository.TodoRepository;
@Service
public class TodoService {
	@Autowired
	private TodoRepository todoRepository;
	
	public Todo createTodo(Todo todo) {
		return todoRepository.save(todo);
	}
	
	public Todo getTodoById(Long id) {
		return todoRepository.findById(id).orElseThrow(()-> new RuntimeException("Todo not Found"));
	}
	public Page<Todo> getAllTodosPages(int page,int size){
		Pageable pageable = PageRequest.of(page, size);
		return todoRepository.findAll(pageable);
	}
	public List<Todo> getTodos(){
		return todoRepository.findAll();
	}
	public Todo updateTodo(Todo todo) {
		return todoRepository.save(todo);
	}
	public void deleteById(Long id) {
		todoRepository.delete(getTodoById(id));
	}
	public void deleteTodo(Todo todo){
		todoRepository.delete(todo);
	}
}
