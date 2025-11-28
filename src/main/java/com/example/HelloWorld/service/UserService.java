package com.example.HelloWorld.service;
import com.example.HelloWorld.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.HelloWorld.Entity.User;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	public User creatUser(User user) {
		return userRepository.save(user);
	}
	public User getUserById(Long id) {
		return userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not Found"));
	}
	
}
