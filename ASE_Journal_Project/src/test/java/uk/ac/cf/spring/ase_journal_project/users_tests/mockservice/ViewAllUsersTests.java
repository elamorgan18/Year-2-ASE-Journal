package uk.ac.cf.spring.ase_journal_project.users_tests.mockservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_journal_project.users.User;
import uk.ac.cf.spring.ase_journal_project.users.UserService;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "admin_user", roles = {"ADMIN"})
public class ViewAllUsersTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private UserService userService;

    @Test
    public void shouldCallServiceAndReturnListUsersView() throws Exception {
        // mock what the service should return
        User user1 = new User("alice", "encodedPass1", "Alice Smith", "alice@mail.com");
        user1.setId(1L);
        user1.setEnabled(true);
        User user2 = new User("bob", "encodedPass2", "Bob Jones", "bob@mail.com");
        user2.setId(2L);
        user2.setEnabled(false);
        when(userService.listAllUsers()).thenReturn(List.of(user1, user2));

        mvc.perform(get("/list-users"))
                .andExpect(status().isOk())
                .andExpect(view().name("users/list-users"))
                .andExpect(model().attributeExists("users"))
                .andExpect(model().attribute("users", List.of(user1, user2)));

        // verify that the service method was called exactly once
        verify(userService, times(1)).listAllUsers();
    }

    @Test
    public void shouldListOnlyNonAdminUsers() throws Exception {
        // mock normal (non-admin) users
        User user1 = new User("alice", "encodedPass1", "Alice Smith", "alice@mail.com");
        user1.setId(1L);
        user1.setEnabled(true);

        User user2 = new User("bob", "encodedPass2", "Bob Jones", "bob@mail.com");
        user2.setId(2L);
        user2.setEnabled(true);

        List<User> users = Arrays.asList(user1, user2);

        // mock the service layer
        when(userService.listAllUsers()).thenReturn(users);

        // call the list-users page
        mvc.perform(get("/list-users"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("users/list-users"))
                .andExpect(model().attributeExists("users"))
                .andExpect(model().attribute("users", users))
                // ensure no user with username 'admin' appears
                .andExpect(model().attribute("users", everyItem(
                        hasProperty("username", not("admin"))
                )));
    }
}
