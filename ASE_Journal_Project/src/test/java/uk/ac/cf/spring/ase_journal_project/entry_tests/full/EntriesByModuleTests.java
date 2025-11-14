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
import uk.ac.cf.spring.ase_journal_project.entry.EntryServiceImpl;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;


import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "standard_user", roles = "USER")
public class EntriesByModuleTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private EntryServiceImpl entryServiceImpl;

    @Test
    public void shouldOnlyHaveCyberSecurityEntriesAppear() throws Exception {

        // given I am on the journal page and when I click on cyber security
        MvcResult result = mvc.perform(get("/entries/module/CYBER_SECURITY"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/module-entries :: moduleEntriesFragment"))
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then Cyber Security entries should appear
        assertTrue(content.contains("Cyber Threat Landscape"));
        assertTrue(content.contains("Penetration Testing"));
        assertTrue(content.contains("Cloud Security"));

        // Other module entries should not appear
        assertFalse(content.contains("Agile Principles Overview"));
        assertFalse(content.contains("Sprint Planning Workshop"));
        assertFalse(content.contains("Agile Tools Overview"));
        assertFalse(content.contains("Java Layered vs Hexagonal"));
        assertFalse(content.contains("Spring Boot Setup"));
        assertFalse(content.contains("Unit tests and full container testing"));

    }

    @Test
    public void shouldOnlyHaveAgileProjectManagementEntriesAppear() throws Exception {

        // given I am on the journal page and when I click on Agile Project Management
        MvcResult result = mvc.perform(get("/entries/module/AGILE_PROJECT_MANAGEMENT"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/module-entries :: moduleEntriesFragment"))
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then Agile Project Management entries should appear
        assertTrue(content.contains("Agile Principles Overview"));
        assertTrue(content.contains("Sprint Planning Workshop"));
        assertTrue(content.contains("Agile Tools Overview"));

        // Other module entries should not appear
        assertFalse(content.contains("Cyber Threat Landscape"));
        assertFalse(content.contains("Penetration Testing"));
        assertFalse(content.contains("Cloud Security"));
        assertFalse(content.contains("Java Layered vs Hexagonal"));
        assertFalse(content.contains("Spring Boot Setup"));
        assertFalse(content.contains("Unit tests and full container testing"));
    }

    @Test
    public void shouldOnlyHaveCommercialApplicationsWithJavaEntriesAppear() throws Exception {

        // given I am on the journal page and when I click on Commercial Applications with Java
        MvcResult result = mvc.perform(get("/entries/module/COMMERCIAL_APPLICATIONS_WITH_JAVA"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/module-entries :: moduleEntriesFragment"))
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then Commercial Applications with Java entries should appear
        assertTrue(content.contains("Java Layered vs Hexagonal"));
        assertTrue(content.contains("Spring Boot Setup"));
        assertTrue(content.contains("Unit tests and full container testing"));

        // Other module entries should not appear
        assertFalse(content.contains("Agile Principles Overview"));
        assertFalse(content.contains("Sprint Planning Workshop"));
        assertFalse(content.contains("Agile Tools Overview"));
        assertFalse(content.contains("Cyber Threat Landscape"));
        assertFalse(content.contains("Penetration Testing"));
        assertFalse(content.contains("Cloud Security"));
    }

    @Test
    public void shouldCreateNewCyberSecurityEntryAndDisplayItInModuleView() throws Exception {

        // Given I am on the journal page
        mvc.perform(get("/journal"))
                .andDo(print())
                .andExpect(status().isOk());

        // When I create a new Cyber Security entry
        mvc.perform(post("/create-entry")
                        .param("title", "My New Cyber Test Entry")
                        .param("module", "CYBER_SECURITY")
                        .param("week", "WEEK_5")
                        .param("content", "Testing full creation and filtering for Cyber Security.")
                        .param("questions", "Does it appear only under Cyber Security?")
                        .param("confidence", "HIGH")
                        .param("deleted", "false"))
                .andDo(print())
                .andExpect(status().is3xxRedirection());

        // When I go back to the journal page and click Cyber Security
        MvcResult result = mvc.perform(get("/entries/module/CYBER_SECURITY"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("entry/module-entries :: moduleEntriesFragment"))
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then the new entry should appear in the Cyber Security section
        assertTrue(content.contains("My New Cyber Test Entry"));
        assertTrue(content.contains("Week 5"));
        assertTrue(content.contains("Confidence: High"));

    }

}
