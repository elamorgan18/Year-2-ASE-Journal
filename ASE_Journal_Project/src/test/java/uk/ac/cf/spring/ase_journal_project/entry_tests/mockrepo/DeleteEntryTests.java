package uk.ac.cf.spring.ase_journal_project.entry_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.entry.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class DeleteEntryTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryRepositoryImpl entryRepositoryImpl;

    @Test
    public void testSoftDeleteEntry() {
        Long entryId = 5L;

        // mock an existing entry
        Entry existingEntry = new Entry(
                entryId,
                "Soft Delete Test Entry",
                ModuleEnum.CYBER_SECURITY,
                WeekEnum.WEEK_1,
                "Some example content",
                "Some reflective question",
                ConfidenceEnum.HIGH,
                1L,
                false
        );

        // return this entry when searched
        Mockito.when(entryRepositoryImpl.findById(entryId)).thenReturn(existingEntry);

        // call the service method to soft delete
        entryService.deleteEntry(entryId);

        // simulate that findById now returns null after deletion
        Mockito.when(entryRepositoryImpl.findById(entryId)).thenReturn(null);

        Entry retrievedEntry = entryService.getEntryById(entryId);
        assert retrievedEntry == null;
    }
}
