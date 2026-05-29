package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.domain.User;

/**
 * @author diego
 * may 27, 2026
 */
@RestController // sirve para manejar las peticiones del cliente
@RequestMapping() // sirve para definir la ruta de cada recurso
public class UserController {

	@GetMapping
	public String test() {
		
		return "hello";
	}
	
	@GetMapping("/{id}")
	public User getUser(@PathVariable long id) {
		return new User(id);
	}
	
	@GetMapping("/all")
	public List<User> getAllUsers() {
		List<User> usersList = new ArrayList<User>();
		usersList.add(new User(1));
		usersList.add(new User(2));
		return usersList;
	}
}
