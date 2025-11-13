package uk.ac.cf.spring.ase_journal_project.journal_tests;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryService;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "standard_user", roles = "USER")
public class JournalControllerTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private EntryService entryService;

    @Test
    public void shouldRenderJournalHomePageWithExpectedContent() throws Exception {
        MvcResult result = mvc.perform(get("/journal"))
                .andExpect(status().isOk())
                .andExpect(view().name("journal/home"))
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("My ASE Reflective Journal"));
        assertTrue(content.contains("Document your studies and your understanding within Applied Software Engineering."));
        assertTrue(content.contains("Create An Entry"));
        assertTrue(content.contains("View All My Entries"));
        assertTrue(content.contains("My Modules"));
    }

    @Test
    public void shouldReturnModuleEntriesFragmentWithEntries() throws Exception {
        // new entry and this should display
        Entry mockEntry = new Entry(
                1L,
                "Java Reflection Entry",
                ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA,
                null,
                "This is a test entry content.",
                "No questions.",
                null,
                102L,
                false
        );

        when(entryService.getEntriesByModuleForUser(ModuleEnum.COMMERCIAL_APPLICATIONS_WITH_JAVA))
                .thenReturn(List.of(mockEntry));

        MvcResult result = mvc.perform(get("/entries/module/COMMERCIAL_APPLICATIONS_WITH_JAVA"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/module-entries :: moduleEntriesFragment"))
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Entries for Commercial Applications with Java"));
        assertTrue(content.contains("Java Reflection Entry"));
    }

}
