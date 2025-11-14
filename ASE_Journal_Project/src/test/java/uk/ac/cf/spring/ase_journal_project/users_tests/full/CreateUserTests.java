package uk.ac.cf.spring.ase_journal_project.users_tests.full;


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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class CreateUserTests {

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldCreateUserAndRedirectToJournalPage() throws Exception {
        // Given I am on the /create-user page
        mvc.perform(get("/create-user"))
                .andExpect(status().isOk());

        // When I submit a valid user creation form
        mvc.perform(post("/create-user")
                        .param("username", "integration_user")
                        .param("password", "securepassword123")
                        .param("fullName", "Integration User")
                        .param("email", "user@hotmail.com"))
                // Then I should be redirected to /journal
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/journal"));

        List<User> users = jdbc.query(
                "SELECT * FROM users",
                (rs, rowNum) -> {
                    User u = new User();
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));
                    u.setFullName(rs.getString("full_name"));
                    u.setEmail(rs.getString("email"));
                    return u;
                }
        );

        // there are already 2 in the database so plus one would be 3
        assertEquals(3, users.size());
        assertEquals("integration_user", users.get(2).getUsername());
    }
}
