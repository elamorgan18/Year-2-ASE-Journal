package uk.ac.cf.spring.ase_journal_project.entry_tests.full;


import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "standard_user", roles = "USER")
public class EditSingleEntryTests {

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldEditSingleEntry() throws Exception {

        Long entryId = 3L;

        // Given I am on the view entries page and entry 3 is visible
        MvcResult given = mvc
                .perform(get("/view-entries"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.containsString("Agile Tools Overview")))
                .andReturn();

        // When I go to the edit page for entry 3
        MvcResult whenEditPage = mvc
                .perform(get("/single-entry/edit/" + entryId))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.containsString("Agile Tools Overview")))
                .andReturn();

        // And I submit an update to entry 3
        MvcResult whenUpdate = mvc
                .perform(post("/edit-entry/" + entryId)
                        .param("title", "Updated Agile Tools Overview")
                        .param("module", "AGILE_PROJECT_MANAGEMENT")
                        .param("week", "WEEK_5") // changed from WEEK_9
                        .param("content", "Exploring Scrum and Kanban.")
                        .param("questions", "Which agile tool (Scrum or Kanban) do I prefer and why?")
                        .param("confidence", "MEDIUM")
                        .param("deleted", "false")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/single-entry/" + entryId))
                .andReturn();

        // Then I should see the updated entry on the single-entry page
        MvcResult then = mvc
                .perform(get("/single-entry/" + entryId))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.containsString("Updated Agile Tools Overview")))
                .andExpect(content().string(Matchers.containsString("Week 5")))
                .andExpect(content().string(Matchers.not(Matchers.containsString("Week 9"))))
                .andReturn();

        // double checks
        String pageContent = then.getResponse().getContentAsString();
        assertTrue(pageContent.contains("Updated Agile Tools Overview"));
        assertTrue(pageContent.contains("Week 5"));
        assertFalse(pageContent.contains("Week 9"));
    }
}