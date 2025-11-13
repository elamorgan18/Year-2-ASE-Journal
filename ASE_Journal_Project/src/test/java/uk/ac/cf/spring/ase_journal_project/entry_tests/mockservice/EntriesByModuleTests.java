package uk.ac.cf.spring.ase_journal_project.entry_tests.mockservice;


import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.entry.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;


@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "standard_user", roles = "USER")
public class EntriesByModuleTests {

    @MockitoBean
    private EntryService entryService;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldReturnEntriesForCyberSecurity() throws Exception {
        List<Entry> mockEntries = List.of(
                new Entry(1L, "Cyber Entry 1", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1, "Cyber content 1", "Cyber questions 1", ConfidenceEnum.MEDIUM, 102L, false),
                new Entry(2L, "Cyber Entry 2", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_2, "Cyber content 2", "Cyber questions 2", ConfidenceEnum.HIGH, 102L, false)
        );

        Mockito.when(entryService.getEntriesByModuleForUser(ModuleEnum.CYBER_SECURITY))
                .thenReturn(mockEntries);

        MvcResult result = mvc.perform(get("/entries/module/CYBER_SECURITY"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("entry/module-entries :: moduleEntriesFragment"))
                .andReturn();

        Mockito.verify(entryService).getEntriesByModuleForUser(ModuleEnum.CYBER_SECURITY);

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Cyber Entry 1"));
        assertTrue(content.contains("Cyber Entry 2"));
        assertTrue(content.contains("Week 1"));
        assertTrue(content.contains("Week 2"));

        assertFalse(content.contains("Module: Agile Project Management"));
        assertFalse(content.contains("Module: Commercial Applications with Java"));
    }

    @Test
    public void shouldReturnEntriesForAgileProjectManagement() throws Exception {
        List<Entry> mockEntries = List.of(
                new Entry(1L, "Agile Entry 1", ModuleEnum.AGILE_PROJECT_MANAGEMENT, WeekEnum.WEEK_3, "Agile content 1", "Agile questions 1", ConfidenceEnum.LOW, 102L, false)
        );

        Mockito.when(entryService.getEntriesByModuleForUser(ModuleEnum.AGILE_PROJECT_MANAGEMENT))
                .thenReturn(mockEntries);

        MvcResult result = mvc.perform(get("/entries/module/AGILE_PROJECT_MANAGEMENT"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("entry/module-entries :: moduleEntriesFragment"))
                .andReturn();

        Mockito.verify(entryService).getEntriesByModuleForUser(ModuleEnum.AGILE_PROJECT_MANAGEMENT);

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Agile Entry 1"));
        assertTrue(content.contains("Week 3"));

        assertFalse(content.contains("Module: Cyber Security"));
        assertFalse(content.contains("Module: Commercial Applications with Java"));
    }

    @Test
    public void shouldReturnEntriesForCommercialApplicationsWithJava() throws Exception {
        List<Entry> mockEntries = List.of(
                new Entry(1L, "SEP Entry 1", ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA, WeekEnum.WEEK_4, "SEP content 1", "SEP questions 1", ConfidenceEnum.HIGH, 102L, false)
        );

        Mockito.when(entryService.getEntriesByModuleForUser(ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA))
                .thenReturn(mockEntries);

        MvcResult result = mvc.perform(get("/entries/module/COMMERCIAL_APPLICATIONS_WITH_JAVA"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("entry/module-entries :: moduleEntriesFragment"))
                .andReturn();

        Mockito.verify(entryService).getEntriesByModuleForUser(ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA);

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("SEP Entry 1"));
        assertTrue(content.contains("Week 4"));

        assertFalse(content.contains("Module: Agile Project Management"));
        assertFalse(content.contains("Module: Cyber Security"));
    }

}

