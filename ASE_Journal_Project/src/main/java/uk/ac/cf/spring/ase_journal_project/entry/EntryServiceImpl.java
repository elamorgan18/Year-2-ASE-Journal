package uk.ac.cf.spring.ase_journal_project.entry;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntryServiceImpl implements EntryService {

    private final EntryRepository entryRepository;

    public EntryServiceImpl(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    // calling the repository add entry method
    public void addEntry(Entry entry) {
        entryRepository.save(entry);
    }

    //calling the repository find all method
    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }
}
