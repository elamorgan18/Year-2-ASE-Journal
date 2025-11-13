package uk.ac.cf.spring.ase_journal_project.entry_tests.mockservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.EntryService;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.never;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "admin_user", roles = {"ADMIN", "USER"})
public class AddEntryTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private EntryService entryService;

    @Test
    public void shouldSubmitEntryAndCallService() throws Exception {
        MvcResult result = mvc
                .perform(post("/create-entry")
                        .param("title", "Cookies in Cyber Security")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "I was taught not to trust Cookies on the train's wifi!")
                        .param("questions","What is your favourite cookie" )
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();

        // verify service was called
        verify(entryService).addEntry(any(Entry.class));

        // check redirecting
        String redirectedUrl = result.getResponse().getRedirectedUrl();
        assertTrue(redirectedUrl.contains("/journal"));

    }

    @Test
    public void shouldNotCallServiceWhenNoTitleValidationFails() throws Exception {
        MvcResult result = mvc
                .perform(post("/create-entry")
                        .param("title", "") // no title given
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "I was taught not to trust Cookies on the train's wifi!")
                        .param("questions","What is your favourite cookie" )
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andDo(print())
                .andExpect(status().isOk()) // form re-rendered
                .andExpect(view().name("entry/create-entry")) // same view returned
                .andReturn();

        // verify that service was not called
        verify(entryService, never()).addEntry(any(Entry.class));
        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Title is required"));

    }

    @Test
    public void shouldFailWhenTitleTooShort() throws Exception {
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Hi") // too short
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "Valid content")
                        .param("questions", "Valid question")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Title must be more than 3 characters"));
    }

    @Test
    public void shouldFailWhenTitleTooLong() throws Exception {
        String longTitle = "T".repeat(51);
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", longTitle)
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "Valid content")
                        .param("questions", "Valid question")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Title cannot exceed 50 characters"));
    }

    @Test
    public void shouldFailWhenWeekMissing() throws Exception {
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Valid title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("content", "Valid content")
                        .param("questions", "Valid question")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Week selection is required"));
    }


    @Test
    public void shouldNotCallServiceWhenModuleValidationFails() throws Exception {
        MvcResult result = mvc
                .perform(post("/create-entry")
                        .param("title", "SQL Cookies")
                        .param("module", " ")
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "I was taught not to trust Cookies on the train's wifi!")
                        .param("questions","What is your favourite cookie" )
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andDo(print())
                .andExpect(status().isOk()) // form re-rendered
                .andExpect(view().name("entry/create-entry")) // same view returned
                .andReturn();

        // verify that service was not called
        verify(entryService, never()).addEntry(any(Entry.class));
        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Module selection is required"));

    }

    @Test
    public void shouldFailWhenContentMissing() throws Exception {
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Valid title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("questions", "Valid question")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Content cannot be empty"));
    }


    @Test
    public void shouldFailWhenContentTooShort() throws Exception {
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Valid title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "Hi")
                        .param("questions", "Valid question")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Content must be more than 3 characters"));
    }


    @Test
    public void shouldFailWhenContentTooLong() throws Exception {
        String longContent = "C".repeat(2001);
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Valid title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", longContent)
                        .param("questions", "Valid question")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Content cannot exceed 2000 characters"));
    }


    @Test
    public void shouldFailWhenQuestionsMissing() throws Exception {
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Valid title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "Valid content")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Questions cannot be empty"));
    }


    @Test
    public void shouldFailWhenQuestionsTooShort() throws Exception {
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Valid title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "Valid content")
                        .param("questions", "Hi")
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Questions must be more than 3 characters"));
    }


    @Test
    public void shouldFailWhenQuestionsTooLong() throws Exception {
        String longQuestions = "Q".repeat(101);
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Valid title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "Valid content")
                        .param("questions", longQuestions)
                        .param("confidence", ConfidenceEnum.HIGH.name())
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Questions cannot exceed 100 characters"));
    }


    @Test
    public void shouldFailWhenConfidenceMissing() throws Exception {
        MvcResult result = mvc.perform(post("/create-entry")
                        .param("title", "Valid title")
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "Valid content")
                        .param("questions", "Valid question")
                        .param("deleted", "false"))
                .andExpect(status().isOk())
                .andExpect(view().name("entry/create-entry"))
                .andReturn();

        verify(entryService, never()).addEntry(any(Entry.class));
        assertTrue(result.getResponse().getContentAsString().contains("Please select your confidence level for this entry"));
    }



}
