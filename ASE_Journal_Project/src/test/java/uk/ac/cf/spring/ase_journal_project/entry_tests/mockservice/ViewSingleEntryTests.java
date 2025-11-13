package uk.ac.cf.spring.ase_journal_project.entry_tests.mockservice;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryServiceImpl;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin_user", roles = {"ADMIN", "USER"})
public class ViewSingleEntryTests {

    @MockitoBean
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testViewSingleEntryMockingService() throws Exception {

        Entry entry = new Entry(10L, "Sql fixation", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_4,
                "Sql fixation cool content", "Sql fixation interesting questions", ConfidenceEnum.HIGH, 102L, false);

        // expected id would be 10 since there are 9 in the database already
        Long expectedId = 10L;

        Mockito.when(entryServiceImpl.getEntryById(expectedId)).thenReturn(entry);


        mvc.perform(MockMvcRequestBuilders.get("/single-entry/{id}", expectedId))
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.containsString("Sql fixation")))
                .andExpect(content().string(Matchers.containsString("Sql fixation cool content")))
                .andExpect(content().string(Matchers.containsString("Sql fixation interesting questions")))
                .andExpect(content().string(Matchers.containsString("Cyber Security")))
                .andExpect(content().string(Matchers.containsString("Week 4")))
                .andExpect(content().string(Matchers.containsString("High")));
    }
}
