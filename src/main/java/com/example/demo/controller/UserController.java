package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.domain.User;
import com.example.demo.service.UserService;

/**
 * @author diego
 * may 27, 2026
 */
@RestController // sirve para manejar las peticiones del cliente
@RequestMapping("/users") // sirve para definir la ruta de cada recurso
@CrossOrigin // sirve para q el servidor reconozca este cliente cuan do el servidor lo reconozca
public class UserController {

	// dependency injection
	@Autowired
	private UserService userService;
	
	@GetMapping
	public String test() {
		
		return "hello";
	}
	
	@GetMapping("/{id}")
	public User getUser(@PathVariable long id) {
		return userService.getUser(id);
	}
	
	public User createUser(@RequestBody User user) {
		return userService.saveUser(user);
	}
	
	@GetMapping("/all")
	public List<User> getAllUsers() {
		List<User> usersList = new ArrayList<User>();
		usersList.add(new User(1));
		usersList.add(new User(2));
		return usersList;
	}
}
