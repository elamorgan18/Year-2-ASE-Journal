package uk.ac.cf.spring.ase_journal_project.entry_tests.mockservice;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import uk.ac.cf.spring.ase_journal_project.entry.core.EntryServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin_user", roles = {"ADMIN", "USER"})
public class DeleteEntryTests {

    @MockitoBean
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testDeleteEntry() throws Exception {
        // I already have nine entries so i will delete one of these and check only 8 there

        // content of entry with id 5 - ('Penetration Testing', 'CYBER_SECURITY', 'WEEK_6', 'Ethical hacking and vulnerability scanning.',
        // 'What ethical considerations should be taken into account during penetration testing?'
        Long entryIdToDelete = 5L;

        // simulate deletion
        Mockito.doNothing().when(entryServiceImpl).deleteEntry(entryIdToDelete);

        // perform POST to delete entry
        mvc.perform(MockMvcRequestBuilders.post("/delete-entry/{id}", entryIdToDelete)
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/view-entries"));

        // verify that the service method was called
        Mockito.verify(entryServiceImpl).deleteEntry(entryIdToDelete);

        // simulate that view-entries no longer includes deleted content
        MvcResult viewEntriesResult = mvc.perform(MockMvcRequestBuilders.get("/view-entries"))
                .andExpect(status().isOk())
                .andReturn();

        String viewEntriesContent = viewEntriesResult.getResponse().getContentAsString();

        // confirm deleted entry's content is not present
        assertFalse(viewEntriesContent.contains("Penetration Testing"));
        assertFalse(viewEntriesContent.contains("CYBER_SECURITY"));
        assertFalse(viewEntriesContent.contains("WEEK_6"));
        assertFalse(viewEntriesContent.contains("Ethical hacking and vulnerability scanning."));
        assertFalse(viewEntriesContent.contains("What ethical considerations should be taken into account during penetration testing?"));

    }
}
