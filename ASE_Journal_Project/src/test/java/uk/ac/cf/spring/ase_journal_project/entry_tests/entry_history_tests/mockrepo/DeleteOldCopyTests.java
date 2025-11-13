package uk.ac.cf.spring.ase_journal_project.entry_tests.entry_history_tests.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_journal_project.entry.Entry;
import uk.ac.cf.spring.ase_journal_project.entry.EntryService;
import uk.ac.cf.spring.ase_journal_project.entry.EntryRepositoryImpl;
import uk.ac.cf.spring.ase_journal_project.entry.history.EntryHistoryRepository;

import uk.ac.cf.spring.ase_journal_project.entry.*;

import java.util.List;

@SpringBootTest
public class DeleteOldCopyTests {

    @Autowired
    private EntryService entryService;

    @MockitoBean
    private EntryRepositoryImpl entryRepositoryImpl;

    @MockitoBean
    private EntryHistoryRepository entryHistoryRepository;

    @Test
    public void testSoftDeleteEntryAndHistory() {
        Long entryId = 10L;

        // main entry
        Entry mainEntry = new Entry(entryId, "Main Entry", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1,
                "Content", "Questions", ConfidenceEnum.HIGH, 1L, false);

        // history entries
        Entry history1 = new Entry(101L, "History Entry 1", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1,
                "Content", "Questions", ConfidenceEnum.HIGH, 1L, false);
        Entry history2 = new Entry(102L, "History Entry 2", ModuleEnum.CYBER_SECURITY, WeekEnum.WEEK_1,
                "Content", "Questions", ConfidenceEnum.HIGH, 1L, false);

        List<Entry> historyEntries = List.of(history1, history2);

        Mockito.when(entryHistoryRepository.findByEntryId(entryId)).thenReturn(historyEntries);

        entryService.deleteEntry(entryId);

        // verify main entry soft delete
        Mockito.verify(entryRepositoryImpl).delete(entryId);

        // verify history entries were fetched
        Mockito.verify(entryHistoryRepository).findByEntryId(entryId);

        // verify each history entry was updated to deleted = true
        Mockito.verify(entryHistoryRepository).update(
                Mockito.eq(history1.getId()),
                Mockito.argThat(Entry::isDeleted)
        );

        Mockito.verify(entryHistoryRepository).update(
                Mockito.eq(history2.getId()),
                Mockito.argThat(Entry::isDeleted)
        );

    }
}
