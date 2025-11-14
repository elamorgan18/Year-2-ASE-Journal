//package uk.ac.cf.spring.ase_journal_project.users_tests.mockrepo;
//
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//import uk.ac.cf.spring.ase_journal_project.users.UserServiceImpl;
//
//import static org.mockito.Mockito.*;
//
//@SpringBootTest
//public class EnableDisableUserTests {
//
//    @MockitoBean
//    private UserRepositoryImpl userRepository;
//
//    @MockitoBean
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private UserServiceImpl userService;
//
//    @Test
//    public void shouldCallDisableUserRepositoryMethod() {
//        // given a user ID
//        Long userId = 5L;
//
//        // when disabling user through the service
//        userService.disableUser(userId);
//
//        // then the repository disable method should be called once
//        verify(userRepository, times(1)).disableUser(userId);
//    }
//
//    @Test
//    public void shouldCallEnableUserRepositoryMethod() {
//        // given a user ID
//        Long userId = 7L;
//
//        // when enabling user through the service
//        userService.enableUser(userId);
//
//        // then the repository enable method should be called once
//        verify(userRepository, times(1)).enableUser(userId);
//    }
//}

package uk.ac.cf.spring.ase_journal_project.users_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.users.User;
import uk.ac.cf.spring.ase_journal_project.users.UserRepository;
import uk.ac.cf.spring.ase_journal_project.users.UserServiceImpl;

import java.util.Optional;

import static org.mockito.Mockito.*;

@SpringBootTest
public class EnableDisableUserTests {

    @MockitoBean
    private UserRepository userRepository;

    @Autowired
    private UserServiceImpl userService;

    @Test
    public void shouldDisableUserBySavingUpdatedEntity() {
        Long userId = 5L;

        User user = new User();
        user.setId(userId);
        user.setEnabled(true);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        userService.disableUser(userId);

        verify(userRepository, times(1)).findById(userId);
        verify(userRepository, times(1)).save(user);
        assert !user.isEnabled();
    }

    @Test
    public void shouldEnableUserBySavingUpdatedEntity() {
        Long userId = 7L;

        User user = new User();
        user.setId(userId);
        user.setEnabled(false);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        userService.enableUser(userId);

        verify(userRepository, times(1)).findById(userId);
        verify(userRepository, times(1)).save(user);
        assert user.isEnabled();
    }
}
