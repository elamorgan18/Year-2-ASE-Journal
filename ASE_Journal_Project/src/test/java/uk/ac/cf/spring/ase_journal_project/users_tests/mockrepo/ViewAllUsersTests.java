package uk.ac.cf.spring.ase_journal_project.users_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.users.User;
import uk.ac.cf.spring.ase_journal_project.users.UserRepositoryImpl;
import uk.ac.cf.spring.ase_journal_project.users.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

import static org.mockito.Mockito.*;

@SpringBootTest
public class ViewAllUsersTests {

    @MockitoBean
    private UserRepositoryImpl userRepository;

    @MockitoBean
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserServiceImpl userService;

    @Test
    public void shouldCallFindAllUsersFromRepository() {

        // I have two users in the database, one user and one admin
        when(userRepository.findAllUsers()).thenReturn(List.of());

        userService.listAllUsers();

        // this will return 1 because admin is not included
        verify(userRepository, times(1)).findAllUsers();
    }
}
