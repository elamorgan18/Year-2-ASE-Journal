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

import static org.hamcrest.Matchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Transactional
@WithMockUser(username = "standard_user", roles = "USER")
public class ViewEntryHistoryTests {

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
        // Mock logged-in user
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("standard_user", "user")
        );

        // Create original entry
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

        // Simulate editing entry (creates history)
        Entry updatedEntry = new Entry(
                originalEntry.getId(),
                "Updated Title",
                ModuleEnum.CYBER_SECURITY,
                WeekEnum.WEEK_2,
                "Updated content",
                "Updated questions",
                ConfidenceEnum.HIGH,
                userService.getCurrentUserId(),
                false
        );
        entryServiceImpl.updateEntry(originalEntry.getId(), updatedEntry);
    }

    @Test
    public void shouldDisplayArchivedEntryWhenViewingHistory() throws Exception {
        // Get archived version created after update
        List<Entry> historyList = entryServiceImpl.getEntryHistory(originalEntry.getId());
        Entry archived = historyList.get(historyList.size() - 1); // last archived entry

        // Perform GET request for that archived entry
        mvc.perform(get("/entry-history/view/" + archived.getId())
                        .with(user("standard_user").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/view-single-entry"))
                .andExpect(model().attributeExists("entry"))
                .andExpect(model().attribute("isHistory", true))
                .andExpect(model().attribute("entry",
                        allOf(
                                hasProperty("title", is("Original Title")),
                                hasProperty("content", is("Original content")),
                                hasProperty("week", is(WeekEnum.WEEK_1)),
                                hasProperty("confidence", is(ConfidenceEnum.MEDIUM))
                        )
                ))
                .andExpect(model().attribute("backLink",
                        is("/single-entry/" + archived.getId())));
    }
}
