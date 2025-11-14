package uk.ac.cf.spring.ase_journal_project.users_tests.full;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_journal_project.users.User;
import uk.ac.cf.spring.ase_journal_project.users.UserRepositoryImpl;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class LogInUserTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private UserRepositoryImpl userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    public void shouldLoginSuccessfullyWithValidCredentials() throws Exception {
        // Given a user exists in the database
        User user = new User("valid_user", passwordEncoder.encode("mypassword"), "Valid User", "Email@google.com");
        user.setEnabled(true);
        userRepository.save(user);
        userRepository.saveRole("valid_user", "ROLE_USER");

        // When the user submits correct credentials
        mvc.perform(formLogin("/login")
                        .user("valid_user")
                        .password("mypassword"))
                // Then login should succeed and redirect to /journal
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/journal"))
                .andExpect(authenticated().withUsername("valid_user"));
    }

    @Test
    public void shouldFailLoginWithInvalidCredentials() throws Exception {
        // When the user submits incorrect credentials
        mvc.perform(formLogin("/login")
                        .user("invalid_user")
                        .password("wrongpassword"))
                // Then login should fail and redirect back to login with ?error
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"))
                .andExpect(unauthenticated());
    }
}
