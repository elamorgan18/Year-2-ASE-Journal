package uk.ac.cf.spring.ase_journal_project.entry;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.ase_journal_project.users.UserService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EntryServiceImpl implements EntryService {

    private final EntryRepository entryRepository;
    private final UserService userService;


    public EntryServiceImpl(EntryRepository entryRepository, UserService userService) {
        this.entryRepository = entryRepository;
        this.userService = userService;

    }

    // calling the repository add entry method and setting date it was created
    public void addEntry(Entry entry) {
        if (entry.getDateCreated() == null) {
            entry.setDateCreated(LocalDateTime.now());
        }

        Long currentUserId = userService.getCurrentUserId();
        entry.setUserId(currentUserId);
        entryRepository.save(entry);
    }

    //calling the repository find all method
    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }


    public List<Entry> getEntriesForCurrentUser() {
        Long currentUserId = userService.getCurrentUserId();
        return entryRepository.findAllByUserId(currentUserId);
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
    public void deleteEntry(Long id) {
        entryRepository.delete(id);
    }

    //get all entries per module for each user
    public List<Entry> getEntriesByModuleForUser(ModuleEnum module) {
        Long currentUserId = userService.getCurrentUserId();
        return entryRepository.findAllByModuleAndUserId(module, currentUserId);
    }

}
