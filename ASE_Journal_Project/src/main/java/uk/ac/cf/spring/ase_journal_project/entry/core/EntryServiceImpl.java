package uk.ac.cf.spring.ase_journal_project.entry.core;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EntryServiceImpl implements EntryService {

    private final EntryRepository entryRepository;


    public EntryServiceImpl(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;

    }

    // calling the repository add entry method and setting date it was created
    public void addEntry(Entry entry) {
        if (entry.getDateCreated() == null) {
            entry.setDateCreated(LocalDateTime.now());
        }
        entryRepository.save(entry);
    }

    //calling the repository find all method
    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }

    //get an entry by the id
    public Entry getEntryById(Long id) {
        return entryRepository.findById(id);
    }

    // update entry but keep existing id
    public void updateEntry(Long id, Entry updatedEntry) {
        entryRepository.update(id, updatedEntry);
    }

    // delete an entry from the database
    public void deleteEntryById(Long id) {
        entryRepository.delete(id);
    }

}
