package uk.ac.cf.spring.ase_journal_project.users_tests.mockservice;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_journal_project.users.UserService;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "admin_user", roles = {"ADMIN"})
public class EnableDisableUserTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private UserService userService;

    @Test
    public void shouldCallDisableUserServiceAndRedirect() throws Exception {
        // given an existing user ID = 1
        Long userId = 1L;

        // when admin posts to /disable-user
        mvc.perform(post("/disable-user")
                        .param("id", userId.toString()))
                .andDo(print())
                // then the controller redirects to /list-users
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/list-users"));

        // and verify the service was called correctly
        verify(userService, times(1)).disableUser(userId);
    }

    @Test
    public void shouldCallEnableUserServiceAndRedirect() throws Exception {
        // given an existing user ID = 2
        Long userId = 2L;

        // when admin posts to /enable-user
        mvc.perform(post("/enable-user")
                        .param("id", userId.toString()))
                .andDo(print())
                // then the controller redirects to /list-users
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/list-users"));

        // and verify the service was called correctly
        verify(userService, times(1)).enableUser(userId);
    }
}