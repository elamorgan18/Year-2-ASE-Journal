package uk.ac.cf.spring.ase_journal_project.entry_tests.mockservice;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryServiceImpl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin_user", roles = {"ADMIN", "USER"})
public class EditSingleEntryTests {

    @MockitoBean
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testUpdateEntryMockingService() throws Exception {
        Long entryId = 10L;

        // original entry with week 4
        Entry originalEntry = new Entry(entryId, "Week Change Test", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_4,
                "Original content", "Original questions", ConfidenceEnum.MEDIUM, 102L, false);

        // updated entry with week 8
        Entry updatedEntry = new Entry(entryId, "Week Change Test", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_8,
                "Original content", "Original questions", ConfidenceEnum.MEDIUM, 102L, false);

        // simulate update
        Mockito.doNothing().when(entryServiceImpl).updateEntry(entryId, updatedEntry);

        // simulate retrieval after update
        Mockito.when(entryServiceImpl.getEntryById(entryId)).thenReturn(updatedEntry);

        // perform POST to update the week
        mvc.perform(MockMvcRequestBuilders.post("/edit-entry/{id}", entryId)
                        .param("title", updatedEntry.getTitle())
                        .param("module", updatedEntry.getModule().name())
                        .param("week", updatedEntry.getWeek().name()) // Changed week
                        .param("content", updatedEntry.getContent())
                        .param("questions", updatedEntry.getQuestions())
                        .param("confidence", updatedEntry.getConfidence().name())
                        .param("deleted", "false")


                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/single-entry/" + entryId));

        // perform GET to confirm week 8 is shown
        MvcResult result = mvc.perform(MockMvcRequestBuilders.get("/single-entry/{id}", entryId))
                .andExpect(status().isOk())
                .andReturn();

        String responseContent = result.getResponse().getContentAsString();

        // confirm the updated value is present
        assertTrue(responseContent.contains("Week 8"));

        // confirm the original value is no longer present
        assertFalse(responseContent.contains(originalEntry.getWeekDescription()));





    }
}
