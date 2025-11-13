package uk.ac.cf.spring.ase_journal_project.entry_tests.entry_history_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.entry.*;
import uk.ac.cf.spring.ase_journal_project.entry.history.EntryHistoryRepository;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "standard_user", roles = "USER")
public class ViewEntryHistoryTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryHistoryRepository entryHistoryRepository;

    @Test
    public void shouldReturnEntryHistoryListWhenHistoryExists() {
        Long entryId = 1L;

        List<Entry> mockHistory = new ArrayList<>();
        mockHistory.add(new Entry(
                1L, "Old Title", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1,
                "Old Content", "Old Questions", ConfidenceEnum.MEDIUM, 1L, false
        ));
        mockHistory.add(new Entry(
                1L, "Older Title", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_2,
                "Older Content", "Older Questions", ConfidenceEnum.LOW, 1L, false
        ));

        // Mock the repository response
        when(entryHistoryRepository.findByEntryId(entryId)).thenReturn(mockHistory);

        // Act
        List<Entry> result = entryService.getEntryHistory(entryId);

        // Assert
        assertEquals(2, result.size());
        assertEquals("Old Title", result.get(0).getTitle());
        assertEquals("Older Title", result.get(1).getTitle());
    }

    @Test
    public void shouldReturnEmptyListWhenNoHistoryExists() {
        Long entryId = 2L;

        // Mock the repository to return an empty list
        when(entryHistoryRepository.findByEntryId(entryId)).thenReturn(new ArrayList<>());

        // Act
        List<Entry> result = entryService.getEntryHistory(entryId);

        // Assert: should return empty list, not null
        assertEquals(0, result.size());
    }
}
