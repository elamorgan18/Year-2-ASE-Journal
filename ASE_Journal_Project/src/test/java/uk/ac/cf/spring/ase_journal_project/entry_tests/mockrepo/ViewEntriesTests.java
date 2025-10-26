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
import uk.ac.cf.spring.ase_journal_project.entry.core.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.core.EntryService;
import uk.ac.cf.spring.ase_journal_project.entry.driven.EntryRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class ViewEntriesTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryRepositoryImpl entryRepositoryImpl;

    @Test
    public void testViewEntries() {

        // mock 9 entries
        List<Entry> mockEntries = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            Entry entry = new Entry();
            entry.setId((long) i);
            entry.setTitle("Entry " + i);
            entry.setModule(ModuleEnum.AGILE_PROJECT_MANAGEMENT);
            entry.setWeek(WeekEnum.WEEK_1);
            entry.setConfidence(ConfidenceEnum.HIGH);
            mockEntries.add(entry);
        }

        Mockito.when(entryRepositoryImpl.findAll()).thenReturn(mockEntries);

        // get the list of all entries created
        List<Entry> allEntries = entryService.getAllEntries();

        assertEquals(9, allEntries.size());
        Entry entry1 = allEntries.get(0);
        assertEquals(1, entry1.getId());
        assertEquals("Entry 1", entry1.getTitle());
        assertEquals("Agile Project Management", entry1.getModuleDescription());
        assertEquals("Week 1", entry1.getWeekDescription());
        assertEquals("High", entry1.getConfidenceDescription());

        // verify repository call
        Mockito.verify(entryRepositoryImpl).findAll();



    }
}
