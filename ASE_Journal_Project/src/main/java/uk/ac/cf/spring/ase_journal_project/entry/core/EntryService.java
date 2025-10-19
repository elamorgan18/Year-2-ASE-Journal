package uk.ac.cf.spring.ase_journal_project.entry.core;


import uk.ac.cf.spring.ase_journal_project.entry.Entry;

import java.util.List;

public interface EntryService {

    void addEntry(Entry entry);
    List<Entry> getAllEntries();
}
