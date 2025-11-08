package uk.ac.cf.spring.ase_journal_project.users;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {


    private final UserRepositoryImpl userRepository;
    private final PasswordEncoder passwordEncoder;

    UserServiceImpl(UserRepositoryImpl userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public void addUser(User user) throws UserServiceException {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setEnabled(true);

            userRepository.save(user);
            userRepository.saveRole(user.getUsername(), "ROLE_USER");

        } catch (DataIntegrityViolationException e) {
            String message = "This username is already taken. Please choose another.";
            throw new UserServiceException(message, e);
        }
    }

    public Long getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findIdByUsername(username);
    }


    public static class UserServiceException extends RuntimeException {
        public UserServiceException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public List<User> listAllUsers() {
        return userRepository.findAllUsers();
    }

    public void disableUser(Long id) {
        userRepository.disableUser(id);
    }

    public void enableUser(Long id) {
        userRepository.enableUser(id);
    }


}
