package uk.ac.cf.spring.ase_journal_project.journal_tests;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "admin_user", roles = {"ADMIN", "USER"})
public class JournalControllerTests {

    @Autowired
    private MockMvc mvc;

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
    }

}
