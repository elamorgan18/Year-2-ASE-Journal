package uk.ac.cf.spring.ase_journal_project.entry_tests.full;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryService;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "standard_user", roles = "USER")
public class DeleteEntryTests {

    @Autowired
    private EntryService entryService;


    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldDeleteEntryAndRedirectToViewEntries() throws Exception {
        // deleting the entry from database with id 5
        Long entryId = 5L;

        // given I am on the view entries page and entry 5 is visible
        mvc.perform(get("/view-entries"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.containsString("Penetration Testing")))
                .andExpect(content().string(Matchers.containsString("Cyber Security")))
                .andExpect(content().string(Matchers.containsString("Week 6")));


        // when I go to the edit page for entry 5
        mvc.perform(get("/single-entry/edit/" + entryId))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.containsString("Penetration Testing")));

        // and I click delete
        mvc.perform(post("/delete-entry/" + entryId)
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/view-entries"));

        // then I should be back on view-entries and entry 5 should be gone
        MvcResult resultAfterDelete = mvc.perform(get("/view-entries"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = resultAfterDelete.getResponse().getContentAsString();
        assertFalse(content.contains("Penetration Testing"));

        // verify that the entry in the database has deleted = true
        Entry deletedEntry = entryService.getEntryByIdIncludingDeleted(entryId);
        assertTrue(deletedEntry.isDeleted(), "Entry should be marked as deleted in the database");


    }
}
