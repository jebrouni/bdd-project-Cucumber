package com.souf.javaya.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.souf.javaya.entity.User;
import com.souf.javaya.repsitory.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;


	public User creatUser(User user) {
		return userRepository.save(user);
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();

	}

	public Optional<User> getUserById(Long id) {
		return userRepository.findById(id);

	}

	public User updateUser(Long id, User userUpdate) {

		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

		user.setName(userUpdate.getName());
		user.setEmail(userUpdate.getEmail());
		user.setPassword(user.getPassword());
		return userRepository.save(user);

	}

	public void deletUserById(Long id) {

		userRepository.deleteById(id);
	}

}
