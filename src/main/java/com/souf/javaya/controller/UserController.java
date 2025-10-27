package com.souf.javaya.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.souf.javaya.entity.User;
import com.souf.javaya.service.UserService;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping
	public ResponseEntity<User> creatUser(@RequestBody User user) {
		
		User savedUser = userService.creatUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);

	}

	@GetMapping
	public List<User> getAllUsers() {
		return userService.getAllUsers();

	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id) {

		Optional<User> user = userService.getUserById(id);

		return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());

	}

	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
		try {
			User updateUser = userService.updateUser(id, userDetails);
			return ResponseEntity.ok(updateUser);
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletUserById(@PathVariable Long id) {

		try {
			userService.deletUserById(id);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}
}
