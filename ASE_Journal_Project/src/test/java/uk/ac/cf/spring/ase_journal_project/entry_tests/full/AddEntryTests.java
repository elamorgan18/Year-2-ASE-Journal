package uk.ac.cf.spring.ase_journal_project.entry_tests.full;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryServiceImpl;
import uk.ac.cf.spring.ase_journal_project.users.UserService;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class AddEntryTests {

    @Autowired
    private UserService userService;

    @Autowired
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private MockMvc mvc;


    @Test
    public void shouldSaveEntryAndGoBackToJournalPage() throws Exception {
//        mvc.perform(formLogin("/login")
//                        .user("standard_user")
//                        .password("user"))
//                // Then login should succeed and redirect to /journal
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/journal"))
//                .andExpect(authenticated().withUsername("standard_user"));

        // Given I am on the /create-entry page
        mvc.perform(get("/create-entry")
                .with(user("standard_user").roles("USER")))
                .andExpect(status().isOk());

        // When I submit a valid journal entry
        mvc.perform(post("/create-entry")
                        .with(csrf())
                        .with(user("standard_user").roles("USER"))
                        .param("title", "Integration Test Entry")
                        .param("module", "COMMERCIAL_APPLICATIONS_WITH_JAVA")
                        .param("week", "WEEK_2")
                        .param("content", "This is a test entry from integration test.")
                        .param("questions", "What is an integration tes?.")
                        .param("confidence", "HIGH"))


                // Then it redirects to the journal page
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/journal"));

        // without this i was getting an error - this fixes "Cannot invoke "org.springframework.security.core.Authentication.getName()" because "auth" is null"
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("standard_user", "user")
        );

        // Then The entry should be saved in the database
        List<Entry> entries = entryServiceImpl.getEntriesForCurrentUser();
        // server starts with 9 entries in database so expect 10
        assertEquals(10 , entries.size());

    }


}