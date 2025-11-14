package uk.ac.cf.spring.ase_journal_project.users_tests.full;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_journal_project.users.User;
import uk.ac.cf.spring.ase_journal_project.users.UserRepositoryImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class EnableDisableUserTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private UserRepositoryImpl userRepository;

    private Long aliceId;
    private Long bobId;

    @BeforeEach
    public void setUp() {
        // Given Admin and two users exist
        userRepository.save(new User("admin", "encodedPass", "Admin User", "admin@mail.com"));
        userRepository.saveRole("admin", "ROLE_ADMIN");

        userRepository.save(new User("alice", "encodedPass", "Alice Smith", "alice@mail.com"));
        userRepository.saveRole("alice", "ROLE_USER");

        userRepository.save(new User("bob", "encodedPass", "Bob Jones", "bob@mail.com"));
        userRepository.saveRole("bob", "ROLE_USER");

        // get user IDs from database
        aliceId = jdbc.queryForObject("SELECT id FROM users WHERE username = 'alice'", Long.class);
        bobId = jdbc.queryForObject("SELECT id FROM users WHERE username = 'bob'", Long.class);
    }

    @Test
    public void shouldDisableUserSuccessfully() throws Exception {
        // When admin submits a disable request for Alice
        mvc.perform(post("/disable-user")
                        .param("id", aliceId.toString())
                        .with(user("admin").roles("ADMIN")))
                // Then it redirects back to /list-users
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/list-users"));

        // Then Alice’s enabled status should be false (0)
        Boolean enabled = jdbc.queryForObject(
                "SELECT enabled FROM users WHERE id = ?",
                Boolean.class,
                aliceId
        );
        assertEquals(false, enabled, "Alice should be disabled (enabled = 0)");
    }

    @Test
    public void shouldEnableUserSuccessfully() throws Exception {
        // Given Bob is disabled first
        jdbc.update("UPDATE users SET enabled = 0 WHERE id = ?", bobId);

        // When admin submits an enable request for Bob
        mvc.perform(post("/enable-user")
                        .param("id", bobId.toString())
                        .with(user("admin").roles("ADMIN")))
                // Then redirect to /list-users
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/list-users"));

        // Then Bob’s enabled status should be true (1)
        Boolean enabled = jdbc.queryForObject(
                "SELECT enabled FROM users WHERE id = ?",
                Boolean.class,
                bobId
        );
        assertEquals(true, enabled, "Bob should be enabled (enabled = 1)");
    }

    @Test
    public void shouldNotAllowNonAdminToDisableUser() throws Exception {
        // When a normal user tries to disable another user
        mvc.perform(post("/disable-user")
                        .param("id", aliceId.toString())
                        .with(user("bob").roles("USER")))
                // expect 403
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/access-denied"));
    }
}