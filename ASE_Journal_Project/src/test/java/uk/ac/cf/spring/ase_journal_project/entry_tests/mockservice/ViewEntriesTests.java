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
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryServiceImpl;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "standard_user", roles = "USER")
public class ViewEntriesTests {

    @MockitoBean
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testViewEntriesMockingService() throws Exception {

        // mock entries
        List<Entry> mockEntries = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            Entry entry = new Entry((long) i,"Entry " + i, ModuleEnum.AGILE_PROJECT_MANAGEMENT, WeekEnum.WEEK_1, "Content " + i, "Questions " + i, ConfidenceEnum.HIGH, 102L, false);
            mockEntries.add(entry);
        }

        Mockito.when(entryServiceImpl.getEntriesForCurrentUser()).thenReturn(mockEntries);

        MvcResult result = mvc
                .perform(get("/view-entries"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        Mockito.verify(entryServiceImpl).getEntriesForCurrentUser();

        String content = result.getResponse().getContentAsString();

        // checking that all 3 entries are present by checking their titles, module, week and confidence
        assertTrue(content.contains("Entry 1"));
        assertTrue(content.contains("Entry 2"));
        assertTrue(content.contains("Entry 3"));
        assertTrue(content.contains("Week 1"));
        assertTrue(content.contains("High"));
        assertTrue(content.contains("Agile Project Management"));
    }
}
