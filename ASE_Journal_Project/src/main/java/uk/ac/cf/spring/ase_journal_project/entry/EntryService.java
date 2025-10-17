package uk.ac.cf.spring.ase_journal_project.entry;


import java.util.List;

public interface EntryService {

    void addEntry(Entry entry);
    List<Entry> getAllEntries();
}
