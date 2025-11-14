package uk.ac.cf.spring.ase_journal_project.entry_tests.entry_history_tests.full;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import uk.ac.cf.spring.ase_journal_project.entry.*;
import uk.ac.cf.spring.ase_journal_project.entry.history.EntryHistoryRepository;
import uk.ac.cf.spring.ase_journal_project.users.UserService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Transactional
@WithMockUser(username = "standard_user", roles = "USER")
public class SaveOldVersionOfEntryTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private EntryHistoryRepository entryHistoryRepository;

    @Autowired
    private UserService userService;

    private Entry originalEntry;

    @BeforeEach
    public void setup() {
        // Set up mock security context so userId is resolvable
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("standard_user", "user")
        );

        // Create an original entry for testing
        originalEntry = new Entry(
                10L,
                "Original Title",
                ModuleEnum.CYBER_SECURITY,
                WeekEnum.WEEK_1,
                "Original content",
                "Original questions",
                ConfidenceEnum.MEDIUM,
                userService.getCurrentUserId(),
                false
        );
        entryServiceImpl.addEntry(originalEntry);
    }

    @Test
    public void shouldSaveOldVersionOfEntryToHistoryWhenUpdating() throws Exception {
        // When submitting an edit request for that entry
        mvc.perform(post("/edit-entry/" + originalEntry.getId())
                        .with(user("standard_user").roles("USER"))
                        .with(csrf())
                        .param("title", "Updated Title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "Updated content")
                        .param("questions", "Updated questions")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/single-entry/" + originalEntry.getId()));

        // Then the main entry should be updated
        Entry updatedEntry = entryServiceImpl.getEntryById(originalEntry.getId());
        assertEquals("Updated Title", updatedEntry.getTitle());
        assertNotEquals(originalEntry.getContent(), updatedEntry.getContent());

        // And a history entry should have been created (will be last in database)
        List<Entry> history = entryServiceImpl.getEntryHistory(originalEntry.getId());
        Entry lastHistory = history.get(history.size() - 1);

        assertEquals("Original Title", lastHistory.getTitle());
        assertEquals("Original content", lastHistory.getContent());
    }
}
