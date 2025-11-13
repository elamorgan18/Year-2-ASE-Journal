package uk.ac.cf.spring.ase_journal_project.entry;

import java.util.List;

public interface EntryRepository {

    void save(Entry entry);
    List<Entry> findAll();
    Entry findById(Long id);
    void update(Long id, Entry entry);
    void delete(Long id);
    List<Entry> findAllByUserId(Long id);
    List<Entry> findAllByModuleAndUserId(ModuleEnum module, Long userId);
    Entry findByIdIncludingDeleted(Long id);

}
