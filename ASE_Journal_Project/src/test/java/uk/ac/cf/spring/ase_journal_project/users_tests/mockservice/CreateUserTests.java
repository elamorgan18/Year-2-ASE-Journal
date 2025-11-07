package uk.ac.cf.spring.ase_journal_project.users_tests.mockservice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.users.User;
import uk.ac.cf.spring.ase_journal_project.users.UserService;
import uk.ac.cf.spring.ase_journal_project.users.UserServiceImpl;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "admin_user", roles = {"ADMIN", "USER"})
public class CreateUserTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private UserService userService;

    @Test
    public void shouldCreateUserAndCallService() throws Exception {
        MvcResult result = mvc.perform(post("/create-user")
                        .param("username", "joe.morgan12345")
                        .param("password", "securepassword123")
                        .param("fullName", "Joe Morgan")
                        .param("email", "joe@hotmail.com"))

                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();

        // verify that the service method was called
        verify(userService).addUser(any(User.class));

        // verify redirection to /journal
        String redirectedUrl = result.getResponse().getRedirectedUrl();
        Assertions.assertNotNull(redirectedUrl);
        assertTrue(redirectedUrl.contains("/journal"));
    }

    @Test
    public void shouldReturnFormIfNoUsernameAndValidationFails() throws Exception {
        mvc.perform(post("/create-user")
                        .param("username", "")
                        .param("password", "password1234")
                        .param("fullName", "Joe Morgan")
                        .param("email", "joe@hotmail.com"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("users/create-user"));

        verify(userService, never()).addUser(any(User.class));
    }

    @Test
    public void shouldReturnFormIfNoPasswordAndValidationFails() throws Exception {
        mvc.perform(post("/create-user")
                        .param("username", "joe.morgan123")
                        .param("password", "")
                        .param("fullName", "Joe Morgan")
                        .param("email", "joe@hotmail.com"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("users/create-user"));

        verify(userService, never()).addUser(any(User.class));
    }

    @Test
    public void shouldReturnFormIfNoFullNameAndValidationFails() throws Exception {
        mvc.perform(post("/create-user")
                        .param("username", "joe.morgan123")
                        .param("password", "password1234")
                        .param("fullName", "")
                        .param("email", "joe@hotmail.com"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("users/create-user"));

        verify(userService, never()).addUser(any(User.class));
    }

    @Test
    public void shouldReturnFormIfNoEmailAndValidationFails() throws Exception {
        mvc.perform(post("/create-user")
                        .param("username", "joe.morgan123")
                        .param("password", "password1234")
                        .param("fullName", "Joe Morgan")
                        .param("email", ""))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("users/create-user"));

        verify(userService, never()).addUser(any(User.class));
    }

    @Test
    public void shouldShowErrorIfUsernameTaken() throws Exception {
        doThrow(new UserServiceImpl.UserServiceException("This username is already taken.", null))
                .when(userService).addUser(any(User.class));

        mvc.perform(post("/create-user")
                        .param("username", "existingUser")
                        .param("password", "securepassword")
                        .param("fullName", "Existing User")
                        .param("email", "joe@hotmail.com"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("users/create-user"));

        verify(userService).addUser(any(User.class));
    }
}

