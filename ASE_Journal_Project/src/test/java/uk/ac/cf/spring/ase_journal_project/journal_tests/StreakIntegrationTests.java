package uk.ac.cf.spring.ase_journal_project.journal_tests;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.entry.*;
import uk.ac.cf.spring.ase_journal_project.users.UserService;

import java.time.LocalDateTime;
import java.time.ZoneId; // Important for consistent date/time

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "standard_user", roles = "USER")
public class StreakIntegrationTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private EntryServiceImpl entryService;

    @Autowired
    private UserService userService;

    @Test
    public void shouldShowCorrectStreakAfterAddingConsecutiveDayEntries() throws Exception {
        // Get the current user ID authenticated by @WithMockUser
        Long userId = userService.getCurrentUserId();

        // Define the base date/time for the entries
        LocalDateTime baseTime = LocalDateTime.now(ZoneId.systemDefault()).withHour(12).withMinute(0).withSecond(0).withNano(0);


        // Create the entries with separated dates
        // Entry 1: Today
        Entry e1 = new Entry(null, "Test 1", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1,
                "Content 1", "Questions 1", ConfidenceEnum.HIGH, userId, false);
        e1.setDateCreated(baseTime); // Today at Noon

        // Entry 2: Yesterday
        Entry e2 = new Entry(null, "Test 2", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1,
                "Content 2", "Questions 2", ConfidenceEnum.HIGH, userId, false);
        e2.setDateCreated(baseTime.minusDays(1)); // Yesterday at Noon

        // Entry 3: Day before Yesterday
        Entry e3 = new Entry(null, "Test 3", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1,
                "Content 3", "Questions 3", ConfidenceEnum.HIGH, userId, false);
        e3.setDateCreated(baseTime.minusDays(2)); // Day before Yesterday at Noon


        // Persist the entries
        entryService.addEntry(e3);
        entryService.addEntry(e2);
        entryService.addEntry(e1);

        int streakNumber = entryService.getCurrentStreakForUser(userId);
        assertEquals(3, streakNumber);

        // Perform the request and check the streak
        MvcResult result = mvc.perform(get("/journal"))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();


        assertTrue(content.matches("(?s).*<span[^>]*>\\s*3\\s*</span>.*"),
                "Streak should be 3 days, but content was:\n" + content);

    }
}

