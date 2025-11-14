package uk.ac.cf.spring.ase_journal_project.entry_tests.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;




@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "standard_user", roles = "USER")
public class ViewEntriesTests {

    @Autowired
    private EntryServiceImpl entryServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldDisplayAllNineJournalEntries() throws Exception {
        MvcResult result = mvc
                .perform(get("/view-entries"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // checking that all 9 entries are present by checking their titles
        assertTrue(content.contains("Agile Principles Overview"));
        assertTrue(content.contains("Sprint Planning Workshop"));
        assertTrue(content.contains("Agile Tools Overview"));
        assertTrue(content.contains("Cyber Threat Landscape"));
        assertTrue(content.contains("Penetration Testing"));
        assertTrue(content.contains("Cloud Security"));
        assertTrue(content.contains("Java Layered vs Hexagonal"));
        assertTrue(content.contains("Spring Boot Setup"));
        assertTrue(content.contains("Unit tests and full container testing"));
    }

    @Test
    public void shouldCreateNewEntryAndDisplayIt() throws Exception {
        // given I am on the journal page
        MvcResult given = mvc
                .perform(get("/journal"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // when I go to the create entry page
        MvcResult whenGoToCreate = mvc
                .perform(get("/create-entry"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // when I submit a new entry
        MvcResult whenCreate = mvc
                .perform(post("/create-entry")
                        .param("title", "I love testing")
                        .param("module", "COMMERCIAL_APPLICATIONS_WITH_JAVA")
                        .param("week", "WEEK_1")
                        .param("content", "Testing entry creation via integration test.")
                        .param("questions", "Did the test pass?")
                        .param("confidence", "HIGH")
                        .param("deleted", "false"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();

        // when I go to the view entries page
        MvcResult whenViewEntries = mvc
                .perform(get("/view-entries"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // then my entry will be there
        String content = whenViewEntries.getResponse().getContentAsString();
        System.out.println(content);

        List<Entry> entries = entryServiceImpl.getAllEntries();

        assertTrue(content.contains("I love testing"));
        assertTrue(content.contains("Module: Commercial Applications with Java"));
        assertTrue(content.contains("Week 1"));
        assertTrue(content.contains("Confidence: High"));

        //making sure my entries now equal 10 in the database just to be sure
        assertEquals(10, entries.size());

    }


}