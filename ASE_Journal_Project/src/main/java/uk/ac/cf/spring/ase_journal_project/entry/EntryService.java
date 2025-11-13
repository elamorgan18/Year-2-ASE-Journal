package uk.ac.cf.spring.ase_journal_project.entry;

import java.util.List;


public interface EntryService {

    void addEntry(Entry entry);
    List<Entry> getAllEntries();
    List<Entry> getEntriesForCurrentUser();
    Entry getEntryById(Long id);
    void updateEntry(Long id, Entry entry);
    List<Entry> getEntryHistory(Long entryId);
    Entry getArchivedEntryByHistoryId(Long historyId);
    void deleteEntry(Long id);
    List<Entry> getEntriesByModuleForUser(ModuleEnum module);
    int getCurrentStreakForUser(Long userId);
    Entry getEntryByIdIncludingDeleted(Long id);
}
