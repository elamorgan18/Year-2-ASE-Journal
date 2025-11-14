////package uk.ac.cf.spring.ase_journal_project.users_tests.full;
////
////
////import org.junit.jupiter.api.BeforeEach;
////import org.junit.jupiter.api.Test;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
////import org.springframework.boot.test.context.SpringBootTest;
////import org.springframework.jdbc.core.JdbcTemplate;
////import org.springframework.test.annotation.DirtiesContext;
////import org.springframework.test.web.servlet.MockMvc;
////import uk.ac.cf.spring.ase_journal_project.users.User;
////import uk.ac.cf.spring.ase_journal_project.users.UserRepository;
////
////import static org.junit.jupiter.api.Assertions.assertEquals;
////import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
////import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
////import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
////import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
////
////@SpringBootTest
////@AutoConfigureMockMvc
////@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
////public class EnableDisableUserTests {
////
////    @Autowired
////    private MockMvc mvc;
////
////    @Autowired
////    private JdbcTemplate jdbc;
////
////    @Autowired
////    private UserRepository userRepository;
////
////    private Long aliceId;
////    private Long bobId;
////
////    @BeforeEach
////    public void setUp() {
////        // Given Admin and two users exist
////        userRepository.save(new User("admin", "encodedPass", "Admin User", "admin@mail.com"));
////        userRepository.saveRole("admin", "ROLE_ADMIN");
////
////        userRepository.save(new User("alice", "encodedPass", "Alice Smith", "alice@mail.com"));
////        userRepository.saveRole("alice", "ROLE_USER");
////
////        userRepository.save(new User("bob", "encodedPass", "Bob Jones", "bob@mail.com"));
////        userRepository.saveRole("bob", "ROLE_USER");
////
////        // get user IDs from database
////        aliceId = jdbc.queryForObject("SELECT id FROM users WHERE username = 'alice'", Long.class);
////        bobId = jdbc.queryForObject("SELECT id FROM users WHERE username = 'bob'", Long.class);
////    }
////
////    @Test
////    public void shouldDisableUserSuccessfully() throws Exception {
////        // When admin submits a disable request for Alice
////        mvc.perform(post("/disable-user")
////                        .param("id", aliceId.toString())
////                        .with(user("admin").roles("ADMIN")))
////                // Then it redirects back to /list-users
////                .andExpect(status().is3xxRedirection())
////                .andExpect(redirectedUrl("/list-users"));
////
////        // Then Alice’s enabled status should be false (0)
////        Boolean enabled = jdbc.queryForObject(
////                "SELECT enabled FROM users WHERE id = ?",
////                Boolean.class,
////                aliceId
////        );
////        assertEquals(false, enabled, "Alice should be disabled (enabled = 0)");
////    }
////
////    @Test
////    public void shouldEnableUserSuccessfully() throws Exception {
////        // Given Bob is disabled first
////        jdbc.update("UPDATE users SET enabled = 0 WHERE id = ?", bobId);
////
////        // When admin submits an enable request for Bob
////        mvc.perform(post("/enable-user")
////                        .param("id", bobId.toString())
////                        .with(user("admin").roles("ADMIN")))
////                // Then redirect to /list-users
////                .andExpect(status().is3xxRedirection())
////                .andExpect(redirectedUrl("/list-users"));
////
////        // Then Bob’s enabled status should be true (1)
////        Boolean enabled = jdbc.queryForObject(
////                "SELECT enabled FROM users WHERE id = ?",
////                Boolean.class,
////                bobId
////        );
////        assertEquals(true, enabled, "Bob should be enabled (enabled = 1)");
////    }
////
////    @Test
////    public void shouldNotAllowNonAdminToDisableUser() throws Exception {
////        // When a normal user tries to disable another user
////        mvc.perform(post("/disable-user")
////                        .param("id", aliceId.toString())
////                        .with(user("bob").roles("USER")))
////                // expect 403
////                .andExpect(status().is3xxRedirection())
////                .andExpect(redirectedUrl("/access-denied"));
////    }
////}
//
//package uk.ac.cf.spring.ase_journal_project.users_tests.full;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.test.annotation.DirtiesContext;
//import org.springframework.test.web.servlet.MockMvc;
//import uk.ac.cf.spring.ase_journal_project.users.User;
//import uk.ac.cf.spring.ase_journal_project.users.UserRepository;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
//public class EnableDisableUserTests {
//
//    @Autowired
//    private MockMvc mvc;
//
//    @Autowired
//    private JdbcTemplate jdbc;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    private Long aliceId;
//    private Long bobId;
//
//    @BeforeEach
//    public void setUp() {
//
//        userRepository.save(new User("admin", "encodedPass", "Admin User", "admin@mail.com"));
//        jdbc.update("INSERT INTO user_roles (username, authority) VALUES ('admin', 'ROLE_ADMIN')");
//
//        userRepository.save(new User("alice", "encodedPass", "Alice Smith", "alice@mail.com"));
//        jdbc.update("INSERT INTO user_roles (username, authority) VALUES ('alice', 'ROLE_USER')");
//
//        userRepository.save(new User("bob", "encodedPass", "Bob Jones", "bob@mail.com"));
//        jdbc.update("INSERT INTO user_roles (username, authority) VALUES ('bob', 'ROLE_USER')");
//
//        aliceId = jdbc.queryForObject("SELECT id FROM users WHERE username = 'alice'", Long.class);
//        bobId = jdbc.queryForObject("SELECT id FROM users WHERE username = 'bob'", Long.class);
//    }
//
//    @Test
//    public void shouldDisableUserSuccessfully() throws Exception {
//
//        mvc.perform(post("/disable-user")
//                        .param("id", aliceId.toString())
//                        .with(user("admin").authorities(() -> "ROLE_ADMIN")))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/list-users"));
//
//        boolean enabled = jdbc.queryForObject(
//                "SELECT enabled FROM users WHERE id = ?",
//                Boolean.class,
//                aliceId
//        );
//
//        assertEquals(false, enabled, "Alice should be disabled (enabled = 0)");
//    }
//
//    @Test
//    public void shouldEnableUserSuccessfully() throws Exception {
//
//        jdbc.update("UPDATE users SET enabled = 0 WHERE id = ?", bobId);
//
//        mvc.perform(post("/enable-user")
//                        .param("id", bobId.toString())
//                        .with(user("admin").authorities(() -> "ROLE_ADMIN")))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/list-users"));
//
//        boolean enabled = jdbc.queryForObject(
//                "SELECT enabled FROM users WHERE id = ?",
//                Boolean.class,
//                bobId
//        );
//
//        assertEquals(true, enabled, "Bob should be enabled (enabled = 1)");
//    }
//
//    @Test
//    public void shouldNotAllowNonAdminToDisableUser() throws Exception {
//
//        mvc.perform(post("/disable-user")
//                        .param("id", aliceId.toString())
//                        .with(user("bob").authorities(() -> "ROLE_USER")))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/access-denied"));
//    }
//}

package uk.ac.cf.spring.ase_journal_project.users_tests.full;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_journal_project.users.User;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class EnableDisableUserTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JdbcTemplate jdbc;

    private Long aliceId;
    private Long bobId;

    @BeforeEach
    public void setUp() {
        // Clean dependent tables first
        jdbc.update("DELETE FROM entry_history");
        jdbc.update("DELETE FROM entry");
        jdbc.update("DELETE FROM users_roles");
        jdbc.update("DELETE FROM roles");
        jdbc.update("DELETE FROM users");

        // Then insert roles and users as before
        jdbc.update("INSERT INTO roles (id, name) VALUES (1, 'ROLE_ADMIN')");
        jdbc.update("INSERT INTO roles (id, name) VALUES (2, 'ROLE_USER')");

        jdbc.update("INSERT INTO users (id, username, password, full_name, email, enabled) " +
                "VALUES (1, 'admin', 'encodedPass', 'Admin User', 'admin@mail.com', true)");
        jdbc.update("INSERT INTO users (id, username, password, full_name, email, enabled) " +
                "VALUES (2, 'alice', 'encodedPass', 'Alice Smith', 'alice@mail.com', true)");
        jdbc.update("INSERT INTO users (id, username, password, full_name, email, enabled) " +
                "VALUES (3, 'bob', 'encodedPass', 'Bob Jones', 'bob@mail.com', true)");

        jdbc.update("INSERT INTO users_roles (user_id, role_id) VALUES (1, 1)");
        jdbc.update("INSERT INTO users_roles (user_id, role_id) VALUES (2, 2)");
        jdbc.update("INSERT INTO users_roles (user_id, role_id) VALUES (3, 2)");

        aliceId = jdbc.queryForObject("SELECT id FROM users WHERE username = 'alice'", Long.class);
        bobId = jdbc.queryForObject("SELECT id FROM users WHERE username = 'bob'", Long.class);
    }


    @Test
    public void shouldDisableUserSuccessfully() throws Exception {
        mvc.perform(post("/disable-user")
                        .param("id", aliceId.toString())
                        .with(user("admin").authorities(() -> "ROLE_ADMIN")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/list-users"));

        Boolean enabled = jdbc.queryForObject(
                "SELECT enabled FROM users WHERE id = ?",
                Boolean.class,
                aliceId
        );
        assertEquals(false, enabled, "Alice should be disabled (enabled = 0)");
    }

    @Test
    public void shouldEnableUserSuccessfully() throws Exception {
        // Disable Bob first
        jdbc.update("UPDATE users SET enabled = 0 WHERE id = ?", bobId);

        mvc.perform(post("/enable-user")
                        .param("id", bobId.toString())
                        .with(user("admin").authorities(() -> "ROLE_ADMIN")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/list-users"));

        Boolean enabled = jdbc.queryForObject(
                "SELECT enabled FROM users WHERE id = ?",
                Boolean.class,
                bobId
        );
        assertEquals(true, enabled, "Bob should be enabled (enabled = 1)");
    }

    @Test
    public void shouldNotAllowNonAdminToDisableUser() throws Exception {
        mvc.perform(post("/disable-user")
                        .param("id", aliceId.toString())
                        .with(user("bob").authorities(() -> "ROLE_USER")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/access-denied"));
    }
}