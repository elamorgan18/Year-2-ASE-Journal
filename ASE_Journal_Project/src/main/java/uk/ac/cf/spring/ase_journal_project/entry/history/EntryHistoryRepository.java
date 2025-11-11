package uk.ac.cf.spring.ase_journal_project.entry.history;

import uk.ac.cf.spring.ase_journal_project.entry.Entry;


public interface EntryHistoryRepository {

    void saveEntryHistory(Entry entry);
}
