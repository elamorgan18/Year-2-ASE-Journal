package uk.ac.cf.spring.ase_journal_project.entry_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.entry.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "standard_user", roles = "USER")
public class EntriesByModuleTests {

    @MockitoBean
    private EntryRepositoryImpl entryRepositoryImpl;

    @Autowired
    private EntryService entryService;

    @Test
    public void shouldReturnEntriesForCyberSecurity() {
        List<Entry> mockEntries = List.of(
                new Entry(1L, "Cyber Entry 1", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1, "Cyber content 1", "Cyber questions 1", ConfidenceEnum.MEDIUM, 102L, false),
                new Entry(2L, "Cyber Entry 2", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_2, "Cyber content 2", "Cyber questions 2", ConfidenceEnum.HIGH, 102L, false)
        );

        Mockito.when(entryRepositoryImpl.findAllByModuleAndUserId(ModuleEnum.CYBER_SECURITY, 102L))
                .thenReturn(mockEntries);

        List<Entry> result = entryService.getEntriesByModuleForUser(ModuleEnum.CYBER_SECURITY);

        assertEquals(2, result.size());
        assertEquals("Cyber Entry 1", result.get(0).getTitle());
        assertEquals("Cyber Entry 2", result.get(1).getTitle());
        assertTrue(result.stream().allMatch(e -> e.getModule() == ModuleEnum.CYBER_SECURITY));

        Mockito.verify(entryRepositoryImpl).findAllByModuleAndUserId(ModuleEnum.CYBER_SECURITY, 102L);
    }

    @Test
    public void shouldReturnEntriesForAgileProjectManagement() {
        List<Entry> mockEntries = List.of(
                new Entry(3L, "Agile Entry 1", ModuleEnum.AGILE_PROJECT_MANAGEMENT, WeekEnum.WEEK_3, "Agile content 1", "Agile questions 1", ConfidenceEnum.LOW, 102L, false)
        );

        Mockito.when(entryRepositoryImpl.findAllByModuleAndUserId(ModuleEnum.AGILE_PROJECT_MANAGEMENT, 102L))
                .thenReturn(mockEntries);

        List<Entry> result = entryService.getEntriesByModuleForUser(ModuleEnum.AGILE_PROJECT_MANAGEMENT);

        assertEquals(1, result.size());
        assertEquals("Agile Entry 1", result.get(0).getTitle());
        assertTrue(result.stream().allMatch(e -> e.getModule() == ModuleEnum.AGILE_PROJECT_MANAGEMENT));

        Mockito.verify(entryRepositoryImpl).findAllByModuleAndUserId(ModuleEnum.AGILE_PROJECT_MANAGEMENT, 102L);
    }

    @Test
    public void shouldReturnEntriesForCommercialApplicationsWithJava() {
        List<Entry> mockEntries = List.of(
                new Entry(4L, "SEP Entry 1", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_4, "SEP content 1", "SEP questions 1", ConfidenceEnum.HIGH, 102L, false)
        );

        Mockito.when(entryRepositoryImpl.findAllByModuleAndUserId(ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, 102L))
                .thenReturn(mockEntries);

        List<Entry> result = entryService.getEntriesByModuleForUser(ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA);

        assertEquals(1, result.size());
        assertEquals("SEP Entry 1", result.get(0).getTitle());
        assertTrue(result.stream().allMatch(e -> e.getModule() == ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA));

        Mockito.verify(entryRepositoryImpl).findAllByModuleAndUserId(ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, 102L);
    }
}