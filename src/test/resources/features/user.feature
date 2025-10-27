Feature: User Management
Scenario: Create a new user
Given I create a user with name "John Doe" and email "john.doe@example.com"
Then the user is created successfully
Scenario: Get all users
Given a user with name "Test" and email "test@example.com" exists
    When I get all users
    Then I receive a list of users
Scenario: Get a user by ID
Given a user with name "John Doe" and email "john.doe@example.com" exists
When I get the user by ID
Then I receive the user details
Scenario: Update a user
Given a user with name "Jane Doe" and email "jane.doe@example.com" exists
When I update the user's name to "Jane Smith" and email to "jane.smith@example.com"
Then the user is updated successfully
Scenario: Delete a user
Given a user with name "John Doe" and email "john.doe@example.com" exists
When I delete the user by ID
Then the user is deleted successfully