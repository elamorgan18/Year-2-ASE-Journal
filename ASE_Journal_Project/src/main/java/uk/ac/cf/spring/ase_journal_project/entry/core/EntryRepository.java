package uk.ac.cf.spring.ase_journal_project.entry.core;

import uk.ac.cf.spring.ase_journal_project.entry.Entry;

import java.util.List;

public interface EntryRepository {

    void save(Entry entry);
    List<Entry> findAll();

}
