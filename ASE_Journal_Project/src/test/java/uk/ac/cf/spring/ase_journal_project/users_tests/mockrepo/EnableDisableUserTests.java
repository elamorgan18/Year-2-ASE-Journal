package uk.ac.cf.spring.ase_journal_project.users_tests.mockrepo;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.users.UserRepositoryImpl;
import uk.ac.cf.spring.ase_journal_project.users.UserServiceImpl;

import static org.mockito.Mockito.*;

@SpringBootTest
public class EnableDisableUserTests {

    @MockitoBean
    private UserRepositoryImpl userRepository;

    @MockitoBean
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserServiceImpl userService;

    @Test
    public void shouldCallDisableUserRepositoryMethod() {
        // given a user ID
        Long userId = 5L;

        // when disabling user through the service
        userService.disableUser(userId);

        // then the repository disable method should be called once
        verify(userRepository, times(1)).disableUser(userId);
    }

    @Test
    public void shouldCallEnableUserRepositoryMethod() {
        // given a user ID
        Long userId = 7L;

        // when enabling user through the service
        userService.enableUser(userId);

        // then the repository enable method should be called once
        verify(userRepository, times(1)).enableUser(userId);
    }
}