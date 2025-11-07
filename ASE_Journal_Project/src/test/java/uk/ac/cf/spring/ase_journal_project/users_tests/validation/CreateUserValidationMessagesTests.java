package uk.ac.cf.spring.ase_journal_project.users_tests.validation;

import jakarta.validation.ConstraintViolation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uk.ac.cf.spring.ase_journal_project.users.User;

import jakarta.validation.Validator;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class CreateUserValidationMessagesTests {

    @Autowired
    private Validator validator;

    //Username missing
    @Test
    void testMissingUsernameTriggersMessage() {
        User user = new User("", "Password123!", "John Doe", "john@example.com");
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Username is required")));
    }

    // Password missing
    @Test
    void testMissingPasswordTriggersMessage() {
        User user = new User("john123", "", "John Doe", "john@example.com");
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Password is required")));
    }

    // Password too short
    @Test
    void testPasswordTooShortTriggersMessage() {
        User user = new User("john123", "12345", "John Doe", "john@example.com");
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Password must be at least 8 characters long")));
    }

    // Full name missing
    @Test
    void testMissingFullNameTriggersMessage() {
        User user = new User("john123", "Password123!", "", "john@example.com");
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Full name is required")));
    }

    // Email missing
    @Test
    void testMissingEmailTriggersMessage() {
        User user = new User("john123", "Password123!", "John Doe", "");
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Email is required")));
    }

    // Invalid email format
    @Test
    void testInvalidEmailTriggersMessage() {
        User user = new User("john123", "Password123!", "John Doe", "invalid-email");
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().equals("Please enter a valid email address")));
    }
}

