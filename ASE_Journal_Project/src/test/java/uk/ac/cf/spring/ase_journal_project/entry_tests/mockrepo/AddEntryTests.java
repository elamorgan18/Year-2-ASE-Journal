package uk.ac.cf.spring.ase_journal_project.entry_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.EntryService;
import uk.ac.cf.spring.ase_journal_project.entry.driven.EntryRepositoryImpl;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;


@SpringBootTest
@AutoConfigureMockMvc
public class AddEntryTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryRepositoryImpl entryRepositoryImpl;


    // Test that the entry gets saved if all conditions are okay
    @Test
    public void testAddEntry() {

        Entry entry = new Entry(
                1L,
                "Cookies in Cyber Security",
                ModuleEnum.CYBER_SECURITY,
                WeekEnum.WEEK_2,
                "I was taught not to trust Cookies on the trains wifi!",
                "What is your favorite color?",
                ConfidenceEnum.HIGH
        );

        entryService.addEntry(entry);
        assertNotNull(entry.getDateCreated());
        verify(entryRepositoryImpl).save(entry);
    }
}
