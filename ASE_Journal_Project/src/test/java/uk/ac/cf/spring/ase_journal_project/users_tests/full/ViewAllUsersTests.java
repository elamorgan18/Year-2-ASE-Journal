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

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class ViewAllUsersTests {

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private UserRepositoryImpl userRepository;

    @BeforeEach
    public void setUp() {
        // Given Admin and two normal users are in the database
        userRepository.save(new User("admin", "encodedPass", "Admin User", "admin@mail.com"));
        userRepository.saveRole("admin", "ROLE_ADMIN");

        userRepository.save(new User("alice", "encodedPass", "Alice Smith", "alice@mail.com"));
        userRepository.saveRole("alice", "ROLE_USER");

        userRepository.save(new User("bob", "encodedPass", "Bob Jones", "bob@mail.com"));
        userRepository.saveRole("bob", "ROLE_USER");
    }

    @Test
    public void shouldDisplayAllUsersExceptAdmin() throws Exception {
        // When Admin visits /list-users
        mvc.perform(get("/list-users").with(user("admin").roles("ADMIN")))
                // Then the page loads successfully
                .andExpect(status().isOk())
                .andExpect(view().name("users/list-users"))
                // contains names of non-admin users
                .andExpect(content().string(containsString("Alice Smith")))
                .andExpect(content().string(containsString("Bob Jones")))
                // does not contain admin’s own name
                .andExpect(content().string(not(containsString("Admin User"))));
    }

    @Test
    public void shouldCreateNewUserAndSeeItInList() throws Exception {
        // Given Admin is logged in
        // When Admin submits a new user creation form
        mvc.perform(post("/create-user")
                        .param("username", "charlie")
                        .param("password", "securepassword123")
                        .param("fullName", "Charlie Brown")
                        .param("email", "charlie@mail.com")
                        .with(user("admin").roles("ADMIN")))
                // Then tt should redirect to /journal
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/journal"));

        // When Admin visits /list-users again
        mvc.perform(get("/list-users").with(user("admin").roles("ADMIN")))
                // Then the new user is visible
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Charlie Brown")));
    }

    @Test
    public void shouldNotAllowNormalUserToAccessListUsers() throws Exception {
        // When: A normal user tries to visit /list-users
        mvc.perform(get("/list-users").with(user("bob").roles("USER")))
                // Then 403
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/access-denied"));
    }

    @Test
    public void shouldHaveCorrectNumberOfUsersInDatabase() {
        // When fetching users directly from DB
        List<User> users = jdbc.query(
                "SELECT * FROM users",
                (rs, rowNum) -> {
                    User u = new User();
                    u.setUsername(rs.getString("username"));
                    u.setFullName(rs.getString("full_name"));
                    u.setEmail(rs.getString("email"));
                    return u;
                });

        // Then there should be 5 (2 in database already and 3 made in the before each)
        assertEquals(5, users.size());
    }
}
