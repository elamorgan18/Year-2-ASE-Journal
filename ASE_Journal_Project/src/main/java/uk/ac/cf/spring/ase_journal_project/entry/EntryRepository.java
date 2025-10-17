package uk.ac.cf.spring.ase_journal_project.entry;

import java.util.List;

public interface EntryRepository {

    void save(Entry entry);
    List<Entry> findAll();

}
