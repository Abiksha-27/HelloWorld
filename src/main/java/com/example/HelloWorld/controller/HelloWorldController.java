package com.example.HelloWorld.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Tag(name="Hello World API")
@RequestMapping
public class HelloWorldController {
	@GetMapping("/h")
	String sayHelloWorld() {
		return "Hello World!";
		
	}

}
