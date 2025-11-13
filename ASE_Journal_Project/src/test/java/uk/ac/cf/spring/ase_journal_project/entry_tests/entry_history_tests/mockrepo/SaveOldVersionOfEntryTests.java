package uk.ac.cf.spring.ase_journal_project.entry_tests.entry_history_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.entry.*;
import uk.ac.cf.spring.ase_journal_project.entry.history.EntryHistoryRepository;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "standard_user", roles = "USER")
public class SaveOldVersionOfEntryTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryRepository entryRepository;

    @MockitoBean
    private EntryHistoryRepository entryHistoryRepository;

    @Test
    public void shouldSaveOldEntryToHistoryWhenUpdating() {
        // Arrange: mock the old and updated entries
        Entry oldEntry = new Entry(
                1L,
                "Old Title",
                ModuleEnum.CYBER_SECURITY,
                WeekEnum.WEEK_2,
                "Old Content",
                "Old Questions",
                ConfidenceEnum.MEDIUM,
                1L,
                false
        );

        Entry updatedEntry = new Entry(
                1L,
                "Updated Title",
                ModuleEnum.CYBER_SECURITY,
                WeekEnum.WEEK_2,
                "Updated Content",
                "Updated Questions",
                ConfidenceEnum.HIGH,
                1L,
                false
        );

        // Mock repository call to return the old entry
        when(entryRepository.findById(1L)).thenReturn(oldEntry);

        entryService.updateEntry(1L, updatedEntry);

        // verify that the old entry was saved to history
        verify(entryHistoryRepository).saveEntryHistory(oldEntry);

        // verify that the updated entry was persisted
        verify(entryRepository).update(1L, updatedEntry);
    }
}
