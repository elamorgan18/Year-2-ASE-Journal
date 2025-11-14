package uk.ac.cf.spring.ase_journal_project.entry_tests.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin_user", roles = {"ADMIN", "USER"})
public class ViewSingleEntryTests {

    @Autowired
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldCreateEntryAndViewSingleEntry() throws Exception {
        // given I am on the journal page
        MvcResult given = mvc
                .perform(get("/journal"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // when I submit a new entry
        MvcResult whenCreate = mvc
                .perform(post("/create-entry")
                        .param("title", "I love testing")
                        .param("module", "COMMERCIAL_APPLICATIONS_WITH_JAVA")
                        .param("week", "WEEK_1")
                        .param("content", "Testing entry creation via integration test.")
                        .param("questions", "Did the test pass?")
                        .param("confidence", "HIGH")
                        .param("deleted", "false"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();

        // when I go to the view entries page
        MvcResult whenViewEntries = mvc
                .perform(get("/view-entries"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // then my entry will be listed
        String listContent = whenViewEntries.getResponse().getContentAsString();
        System.out.println(listContent);

        // id will be 10 since there are 9 entries already in the database
        List<Entry> entries = entryServiceImpl.getAllEntries();

        // this will get the entry that i just created
        Entry createdEntry = entries.stream()
                .filter(e -> e.getTitle().equals("I love testing"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Entry not found"));

        Long entryId = createdEntry.getId();

        assertEquals(10, entries.size());

        // when I view the single entry details
        MvcResult whenViewSingleEntry = mvc
                .perform(get("/single-entry/" + entryId))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // then I should see the full entry details
        String detailContent = whenViewSingleEntry.getResponse().getContentAsString();

        assertTrue(detailContent.contains("I love testing"));
        assertTrue(detailContent.contains("Commercial Applications with Java"));
        assertTrue(detailContent.contains("Week 1"));
        assertTrue(detailContent.contains("Testing entry creation via integration test."));
        assertTrue(detailContent.contains("Did the test pass?"));
        assertTrue(detailContent.contains("High"));

    }

}
