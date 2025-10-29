package uk.ac.cf.spring.ase_journal_project.entry.core;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.ase_journal_project.entry.driven.EntryRepositoryImpl;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EntryServiceImpl implements EntryService {

    private final EntryRepository entryRepository;
    private final EntryRepositoryImpl entryRepositoryImpl;

    public EntryServiceImpl(EntryRepository entryRepository, EntryRepositoryImpl entryRepositoryImpl) {
        this.entryRepository = entryRepository;
        this.entryRepositoryImpl = entryRepositoryImpl;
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

    public Entry getEntryById(Long id) {
        return entryRepository.findById(id);
    }

    public void updateEntry(Long id, Entry updatedEntry) {
        Entry existingEntry = entryRepository.findById(id);
        if (existingEntry != null) {
            // reconstruct a new Entry object with updated fields
            Entry newEntry = new Entry(
                    id,
                    updatedEntry.getTitle(),
                    updatedEntry.getModule(),
                    updatedEntry.getWeek(),
                    updatedEntry.getContent(),
                    updatedEntry.getQuestions(),
                    updatedEntry.getConfidence()
            );

            // preserve the original creation date
            newEntry.setDateCreated(existingEntry.getDateCreated());

            // save the updated entry
            entryRepository.save(newEntry);
        }

    }
}
