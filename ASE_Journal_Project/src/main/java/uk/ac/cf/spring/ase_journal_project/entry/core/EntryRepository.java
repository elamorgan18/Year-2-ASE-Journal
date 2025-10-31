package uk.ac.cf.spring.ase_journal_project.entry.core;

import java.util.List;

public interface EntryRepository {

    void save(Entry entry);
    List<Entry> findAll();
    Entry findById(Long id);
    void update(Long id, Entry entry);
    void delete(Long id);

}
