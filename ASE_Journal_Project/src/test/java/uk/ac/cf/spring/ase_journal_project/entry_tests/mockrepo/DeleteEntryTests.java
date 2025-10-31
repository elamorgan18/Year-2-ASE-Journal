package uk.ac.cf.spring.ase_journal_project.entry_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.entry.core.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.core.EntryService;
import uk.ac.cf.spring.ase_journal_project.entry.driven.EntryRepositoryImpl;

import static org.junit.jupiter.api.Assertions.assertNull;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class DeleteEntryTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryRepositoryImpl entryRepositoryImpl;

    @Test
    public void testDeleteEntryMockingRepository() {
        Long entryId = 5L;

        // simulate successful deletion
        Mockito.doNothing().when(entryRepositoryImpl).delete(entryId);

        // call the service method
        entryService.deleteEntry(entryId);

        // simulate that the entry is no longer found
        Mockito.when(entryRepositoryImpl.findById(entryId)).thenReturn(null);

        // try to retrieve the deleted entry
        Entry retrievedEntry = entryService.getEntryById(entryId);

        // confirm it's gone
        assertNull(retrievedEntry);

        // verify repository interactions
        Mockito.verify(entryRepositoryImpl).delete(entryId);
        Mockito.verify(entryRepositoryImpl).findById(entryId);
    }
}

