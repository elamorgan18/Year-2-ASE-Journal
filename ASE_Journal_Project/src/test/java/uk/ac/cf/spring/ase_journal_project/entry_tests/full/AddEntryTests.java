package uk.ac.cf.spring.ase_journal_project.entry_tests.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.EntryServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class AddEntryTests {

    @Autowired
    private EntryServiceImpl entryServiceImpl;


        // this test sees if the database holds 9 entries
    @Test
    public void shouldGetNineEntries() throws Exception {
        List<Entry> entries = entryServiceImpl.getAllEntries();
        System.out.println("Number of entries found: " + entries.size());
        System.out.println("Entries found:");
        entries.forEach(e -> System.out.println(" - " + e.getTitle()));


        assertEquals(9, entries.size());
    }

    @Test
    public void shouldAddEntry() throws Exception {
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