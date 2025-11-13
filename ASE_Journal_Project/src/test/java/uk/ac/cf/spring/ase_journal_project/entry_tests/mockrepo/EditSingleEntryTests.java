package uk.ac.cf.spring.ase_journal_project.entry_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryService;
import uk.ac.cf.spring.ase_journal_project.entry.EntryRepositoryImpl;
import uk.ac.cf.spring.ase_journal_project.entry.history.EntryHistoryRepository;
import uk.ac.cf.spring.ase_journal_project.entry.history.EntryHistoryRepositoryImpl;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class EditSingleEntryTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryRepositoryImpl entryRepositoryImpl;
    @MockitoBean
    private EntryHistoryRepository entryHistoryRepository;

    @Test
    public void testEditSingleEntryMockingRepository() {

        // new entry id would be 10 since there are 9 entries already in the database.
        Long entryId = 10L;

        // original entry
        Entry originalEntry = new Entry(entryId, "This is a Change Test", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_4,
                "Original content", "Original questions", ConfidenceEnum.MEDIUM, 102L, false);

        // updated entry - everything has changed
        Entry updatedEntry = new Entry(entryId, "This is the Updated version", ModuleEnum.AGILE_PROJECT_MANAGEMENT, WeekEnum.WEEK_8,
                "Updated content", "Updated questions", ConfidenceEnum.HIGH, 102L, false);

        Mockito.doNothing().when(entryHistoryRepository).saveEntryHistory(Mockito.any());

        Mockito.when(entryRepositoryImpl.findById(entryId)).thenReturn(originalEntry);

        // update
        entryService.updateEntry(entryId, updatedEntry);

        // retrieval after update
        Mockito.when(entryRepositoryImpl.findById(entryId)).thenReturn(updatedEntry);

        // retrieve the entry after update
        Entry retrievedEntry = entryService.getEntryById(entryId);

        //confirm all fields have changed
        assertEquals(entryId, retrievedEntry.getId());
        assertEquals("This is the Updated version", retrievedEntry.getTitle());
        assertEquals("Agile Project Management", retrievedEntry.getModuleDescription());
        assertEquals("Week 8", retrievedEntry.getWeekDescription());
        assertEquals("Updated content", retrievedEntry.getContent());
        assertEquals("Updated questions", retrievedEntry.getQuestions());
        assertEquals("High", retrievedEntry.getConfidenceDescription());

        //confirm that the original entry is no longer present
        assertNotEquals(originalEntry.getTitle(), retrievedEntry.getTitle());
        assertNotEquals(originalEntry.getModuleDescription(), retrievedEntry.getModuleDescription());
        assertNotEquals(originalEntry.getWeekDescription(), retrievedEntry.getWeekDescription());
        assertNotEquals(originalEntry.getContent(), retrievedEntry.getContent());
        assertNotEquals(originalEntry.getQuestions(), retrievedEntry.getQuestions());
        assertNotEquals(originalEntry.getConfidenceDescription(), retrievedEntry.getConfidenceDescription());

        // verify repository interactions
        Mockito.verify(entryRepositoryImpl, Mockito.times(2)).findById(entryId);
        Mockito.verify(entryRepositoryImpl).update(entryId, updatedEntry);
        Mockito.verify(entryHistoryRepository).saveEntryHistory(originalEntry);
    }


    @Test
    public void testUpdateEntryWithInvalidId() {
        Long invalidId = 999L;
        Entry updatedEntry = new Entry(invalidId, "Invalid Update", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1,
                "Content", "Questions", ConfidenceEnum.LOW, 102L, false);

        Mockito.when(entryRepositoryImpl.findById(invalidId)).thenReturn(null);

        // simulate repository throwing exception or doing nothing
        Mockito.doThrow(new RuntimeException("Entry not found")).when(entryRepositoryImpl).update(invalidId, updatedEntry);

        Mockito.doNothing().when(entryHistoryRepository).saveEntryHistory(Mockito.any());

        assertThrows(RuntimeException.class, () -> entryService.updateEntry(invalidId, updatedEntry));
        Mockito.verify(entryRepositoryImpl).update(invalidId, updatedEntry);
    }

}

