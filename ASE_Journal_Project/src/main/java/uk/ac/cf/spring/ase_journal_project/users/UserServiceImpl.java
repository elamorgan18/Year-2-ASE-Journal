package uk.ac.cf.spring.ase_journal_project.users;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepositoryImpl userRepository;
    private final PasswordEncoder passwordEncoder;

    UserServiceImpl(UserRepositoryImpl userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void addUser(User user) {
        String plaintextPassword = user.getPassword();

        String encodedPassword = passwordEncoder.encode(plaintextPassword);

        // set the encoded password back into the user object
        // This is the password that gets saved to the database
        user.setPassword(encodedPassword);
        userRepository.save(user);

        userRepository.saveRole(user.getUsername(), "ROLE_USER");
    }


}
