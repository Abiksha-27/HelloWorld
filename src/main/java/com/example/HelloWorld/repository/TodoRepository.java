package com.example.HelloWorld.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.HelloWorld.Entity.Todo;
import com.example.HelloWorld.Entity.User;

public interface TodoRepository extends JpaRepository<Todo,Long> {
	

}
