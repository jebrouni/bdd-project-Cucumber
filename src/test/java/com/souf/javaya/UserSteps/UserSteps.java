package com.souf.javaya.UserSteps;

import com.souf.javaya.TtdProjectSpringbootApplication;
import com.souf.javaya.entity.User;
import com.souf.javaya.repsitory.UserRepository;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.spring.CucumberContextConfiguration;

import org.junit.jupiter.api.Assertions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;

@CucumberContextConfiguration
@SpringBootTest(classes = TtdProjectSpringbootApplication.class, webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class UserSteps {

	@Autowired
	private TestRestTemplate restTemplate;

	@Autowired
	private UserRepository userRepository;

	private ResponseEntity<User> responseEntity;
	private ResponseEntity<User[]> responseEntityList;
	
	private User createdUser;
	
	@Before
	@Transactional
	public void setUp() {
		userRepository.deleteAll();
	}

	@Given("I create a user with name {string} and email {string}")
	public void i_create_a_user_with_name_and_email(String name, String email) {
		User user = new User();
		user.setName(name);
		user.setEmail(email);
		responseEntity = restTemplate.postForEntity("http://localhost:8080/api/users", user, User.class);
		createdUser = responseEntity.getBody();
	}

	@Then("the user is created successfully")
	public void the_user_is_created_successfully() {
		Assertions.assertNotNull(createdUser.getId());
		Assertions.assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
	}


	@When("I get all users")
	public void i_get_all_users() {
	    responseEntityList = restTemplate.getForEntity(
	            "http://localhost:8080/api/users", User[].class);
	    System.out.println("HTTP Status Code: " + responseEntityList.getStatusCode());
		
	
	}

	@Then("I receive a list of users")
	public void i_receive_a_list_of_users() {
		
	    Assertions.assertTrue(responseEntityList.getBody().length > 0);
	    Assertions.assertEquals(HttpStatus.OK, responseEntityList.getStatusCode());
	}

	@Given("a user with name {string} and email {string} exists")
	public void a_user_with_name_and_email_exists(String name, String email) {
		User user = new User();
		user.setName(name);
		user.setEmail(email);
		createdUser = userRepository.save(user);
	}

	@When("I get the user by ID")
	public void i_get_the_user_by_id() {
		responseEntity = restTemplate.getForEntity("http://localhost:8080/api/users/" + createdUser.getId(),
				User.class);
	}

	@Then("I receive the user details")
	public void i_receive_the_user_details() {
		User user = responseEntity.getBody();
		Assertions.assertNotNull(user);
		Assertions.assertEquals(createdUser.getId(), user.getId());
		Assertions.assertEquals(createdUser.getName(), user.getName());
		Assertions.assertEquals(createdUser.getEmail(), user.getEmail());
		Assertions.assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
	}

	@When("I update the user's name to {string} and email to {string}")
	public void i_update_the_user_s_name_to_and_email_to(String newName, String newEmail) {
		createdUser.setName(newName);
		createdUser.setEmail(newEmail);
		restTemplate.put("http://localhost:8080/api/users/" + createdUser.getId(), createdUser);
	}

	@Then("the user is updated successfully")
	public void the_user_is_updated_successfully() {
		User updatedUser = userRepository.findById(createdUser.getId()).orElse(null);
		Assertions.assertNotNull(updatedUser);
		Assertions.assertEquals(createdUser.getId(), updatedUser.getId());
		Assertions.assertEquals(createdUser.getName(), updatedUser.getName());
		Assertions.assertEquals(createdUser.getEmail(), updatedUser.getEmail());
	}

	@When("I delete the user by ID")
	public void i_delete_the_user_by_id() {
		restTemplate.delete("http://localhost:8080/api/users/" + createdUser.getId());
	}

	@Then("the user is deleted successfully")
	public void the_user_is_deleted_successfully() {
		boolean userExists = userRepository.existsById(createdUser.getId());
		Assertions.assertFalse(userExists);
	}
}
