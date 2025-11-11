package uk.ac.cf.spring.ase_journal_project.entry.history;

import uk.ac.cf.spring.ase_journal_project.entry.Entry;

import java.util.List;


public interface EntryHistoryRepository {

    void saveEntryHistory(Entry entry);

    List<Entry> findByEntryId(Long entryId);

    Entry findHistoryByHistoryId(Long historyId);
}
