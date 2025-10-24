package uk.ac.cf.spring.ase_journal_project.entry_tests.mockservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_journal_project.entry.ConfidenceEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.entry.WeekEnum;
import uk.ac.cf.spring.ase_journal_project.entry.core.EntryService;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.never;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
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
                        .param("confidence", ConfidenceEnum.HIGH.name()))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();

        // verify service was called
        verify(entryService).addEntry(org.mockito.ArgumentMatchers.any(Entry.class));

        // check redirecting
        String redirectedUrl = result.getResponse().getRedirectedUrl();
        assertTrue(redirectedUrl.contains("/journal"));

    }

    @Test
    public void shouldNotCallServiceWhenValidationFails() throws Exception {
        MvcResult result = mvc
                .perform(post("/create-entry")
                        .param("title", "") // no title given
                        .param("module", ModuleEnum.CYBER_SECURITY.name())
                        .param("week", WeekEnum.WEEK_2.name())
                        .param("content", "I was taught not to trust Cookies on the train's wifi!")
                        .param("questions","What is your favourite cookie" )
                        .param("confidence", ConfidenceEnum.HIGH.name()))
                .andDo(print())
                .andExpect(status().isOk()) // form re-rendered
                .andExpect(view().name("entry/create-entry")) // same view returned
                .andReturn();

        // verify that service was not called
        verify(entryService, never()).addEntry(org.mockito.ArgumentMatchers.any(Entry.class));
        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Title is required"));

    }
}
