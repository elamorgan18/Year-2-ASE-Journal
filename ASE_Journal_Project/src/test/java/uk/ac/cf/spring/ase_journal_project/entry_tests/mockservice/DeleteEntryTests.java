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
import uk.ac.cf.spring.ase_journal_project.entry.EntryServiceImpl;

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
    public void testDeleteEntryControllerCall() throws Exception {
        Long entryIdToDelete = 5L;

        mvc.perform(MockMvcRequestBuilders.post("/delete-entry/{id}", entryIdToDelete)
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/view-entries"));

        Mockito.verify(entryServiceImpl).deleteEntry(entryIdToDelete);
    }
}
