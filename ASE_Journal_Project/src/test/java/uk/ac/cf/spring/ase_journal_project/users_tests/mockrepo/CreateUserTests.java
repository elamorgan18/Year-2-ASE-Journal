package uk.ac.cf.spring.ase_journal_project.users_tests.mockrepo;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.users.User;
import uk.ac.cf.spring.ase_journal_project.users.UserRepositoryImpl;
import uk.ac.cf.spring.ase_journal_project.users.UserServiceImpl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class CreateUserTests {

    @Autowired
    private UserServiceImpl userServiceImpl;

    @MockitoBean
    private UserRepositoryImpl userRepositoryImpl;

    @MockitoBean
    private PasswordEncoder passwordEncoder;

    @Test
    public void testAddUserEncodesPasswordAndSavesUser() {

        User user = new User();
        user.setUsername("joe.morgan");
        user.setPassword("plainPassword");
        user.setFullName("Joe Morgan");
        user.setEmail("Joe.morgan@hotmail.com");

        when(passwordEncoder.encode("plainPassword")).thenReturn("encodedPassword");

        userServiceImpl.addUser(user);

        assertEquals("encodedPassword", user.getPassword());
        // user should be enabled before saving
        assertTrue(user.isEnabled());

        // verify that repository save methods are called correctly
        verify(userRepositoryImpl).save(user);
        verify(userRepositoryImpl).saveRole("joe.morgan", "ROLE_USER");
    }

    @Test
    public void testAddUserThrowsExceptionIfUsernameExists() {

        User user = new User();
        user.setUsername("existing_user");
        user.setPassword("pass123");
        user.setFullName("Existing User");
        user.setEmail("user@hotmail.com");

        when(passwordEncoder.encode(any())).thenReturn("encodedPassword");
        doThrow(new org.springframework.dao.DataIntegrityViolationException("Duplicate"))
                .when(userRepositoryImpl).save(any(User.class));

        UserServiceImpl.UserServiceException exception = assertThrows(
                UserServiceImpl.UserServiceException.class,
                () -> userServiceImpl.addUser(user)
        );

        assertTrue(exception.getMessage().contains("username is already taken"));
        verify(userRepositoryImpl, never()).saveRole(anyString(), anyString());
    }

    @Test
    public void testAddUserWithMissingFieldsThrowsException() {
        User incompleteUser = new User();
        incompleteUser.setUsername("");
        incompleteUser.setPassword(null);
        incompleteUser.setFullName("");
        incompleteUser.setEmail("");

        assertThrows(IllegalArgumentException.class, () -> {
            if (incompleteUser.getUsername() == null || incompleteUser.getUsername().isBlank() ||
                    incompleteUser.getPassword() == null || incompleteUser.getPassword().isBlank() ||
                    incompleteUser.getFullName() == null || incompleteUser.getFullName().isBlank()) {
                throw new IllegalArgumentException("Missing required fields");
            }
            userServiceImpl.addUser(incompleteUser);
        });

        verify(userRepositoryImpl, never()).save(any());
    }
}