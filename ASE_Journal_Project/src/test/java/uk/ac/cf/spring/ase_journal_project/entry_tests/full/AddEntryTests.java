package uk.ac.cf.spring.ase_journal_project.entry_tests.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.EntryServiceImpl;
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
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private MockMvc mvc;


    @Test
    public void shouldGoBackToJournalPageAndSaveEntry() throws Exception {
        // Given I am on the /create-entry page
        mvc.perform(get("/create-entry"))
                .andExpect(status().isOk());

        // When I submit a valid journal entry
        mvc.perform(post("/create-entry")
                        .param("title", "Integration Test Entry")
                        .param("module", "COMMERCIAL_APPLICATIONS_WITH_JAVA")
                        .param("week", "WEEK_2")
                        .param("content", "This is a test entry from integration test.")
                        .param("questions", "What is an integration tes?.")
                        .param("confidence", "HIGH"))
                // Then it redirects to the journal page
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/journal"));

        // Then The entry should be saved in the database
        List<Entry> entries = entryServiceImpl.getAllEntries();
        assertEquals(10 , entries.size());

    }


        // this test sees if the database holds 9 entries
    @Test
    public void shouldGetNineEntries()  {
        List<Entry> entries = entryServiceImpl.getAllEntries();
        System.out.println("Number of entries found: " + entries.size());
        System.out.println("Entries found:");
        entries.forEach(e -> System.out.println(" - " + e.getTitle()));


        assertEquals(9, entries.size());
    }

    @Test
    public void shouldAddEntry()  {
        // get amount of entries there at the start = 9
        List<Entry> initialEntries = entryServiceImpl.getAllEntries();
        assertEquals(9, initialEntries.size());

        //create a new entry
        Entry entry = new Entry();
        entry.setTitle("Test Entry");
        entry.setModule(ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA);
        entry.setWeek(WeekEnum.WEEK_2);
        entry.setContent("Test Content");
        entry.setConfidence(ConfidenceEnum.HIGH);
        entry.setQuestions("What is an integration test?");
        entryServiceImpl.addEntry(entry);

        //check if it has been saved
        List<Entry> entriesAfter = entryServiceImpl.getAllEntries();
        assertEquals(10, entriesAfter.size());
    }

    @Test
    public void shouldStillHaveNineEntriesIfSaveFails() {

        List<Entry> initialEntries = entryServiceImpl.getAllEntries();
        assertEquals(9, initialEntries.size());

        // invalid because no title given
        Entry invalidEntry = new Entry();
        invalidEntry.setModule(ModuleEnum.CYBER_SECURITY);
        invalidEntry.setWeek(WeekEnum.WEEK_5);
        invalidEntry.setContent("This entry is missing a title.");
        invalidEntry.setQuestions("What is an integration test?");
        invalidEntry.setConfidence(ConfidenceEnum.MEDIUM);

        try {
            entryServiceImpl.addEntry(invalidEntry);
        } catch (Exception e) {
            System.out.println("Expected exception caught: " + e.getMessage());
        }

        List<Entry> updatedEntries = entryServiceImpl.getAllEntries();
        assertEquals(9, updatedEntries.size());
    }


}