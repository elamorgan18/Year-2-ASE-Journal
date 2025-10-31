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

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class ViewSingleEntryTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryRepositoryImpl entryRepositoryImpl;

    @Test
    public void testViewSingleEntry() {
        // expected id for new entry would be 10 since there are 9 in there already
        Long expectedId = 10L;
        Entry entry = new Entry(expectedId, "Sql fixation", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_4,
                "Sql fixation cool content", "Sql fixation interesting questions", ConfidenceEnum.HIGH);

        Mockito.when(entryRepositoryImpl.findById(expectedId)).thenReturn(entry);

        Entry retrievedEntry = entryService.getEntryById(expectedId);

        assertEquals(expectedId, retrievedEntry.getId());
        assertEquals("Sql fixation", retrievedEntry.getTitle());
        assertEquals("Cyber Security", retrievedEntry.getModuleDescription());
        assertEquals("Sql fixation cool content", retrievedEntry.getContent());
        assertEquals("Sql fixation interesting questions", retrievedEntry.getQuestions());
        assertEquals("Week 4", retrievedEntry.getWeekDescription());
        assertEquals("High", retrievedEntry.getConfidenceDescription());

        // verify that the repository is called
        Mockito.verify(entryRepositoryImpl).findById(expectedId);
    }



}
