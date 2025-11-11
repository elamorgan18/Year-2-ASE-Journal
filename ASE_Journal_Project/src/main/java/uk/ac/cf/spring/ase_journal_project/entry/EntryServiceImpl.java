package uk.ac.cf.spring.ase_journal_project.entry;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.ase_journal_project.entry.history.EntryHistoryRepository;
import uk.ac.cf.spring.ase_journal_project.entry.history.EntryHistoryRepositoryImpl;
import uk.ac.cf.spring.ase_journal_project.users.UserService;

import java.time.LocalDateTime;
import java.util.List;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


@Service
public class EntryServiceImpl implements EntryService {

    private final EntryRepository entryRepository;
    private final UserService userService;
    private final EntryHistoryRepository entryHistoryRepository;


    public EntryServiceImpl(EntryRepository entryRepository, UserService userService, EntryHistoryRepository entryHistoryRepository) {
        this.entryRepository = entryRepository;
        this.userService = userService;
        this.entryHistoryRepository = entryHistoryRepository;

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

        // get current entry from entry repository .findById
        // call the entry history repository passing in the current entry from previous line
        Entry currentEntry = entryRepository.findById(id);
        entryHistoryRepository.saveEntryHistory(currentEntry);

        entryRepository.update(id, updatedEntry);
    }

    public List<Entry> getEntryHistory(Long entryId) {
        return entryHistoryRepository.findByEntryId(entryId);
    }


    @Override
    public Entry getArchivedEntryByHistoryId(Long historyId) {
        return entryHistoryRepository.findHistoryByHistoryId(historyId);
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

    public int getCurrentStreakForUser(Long userId) {
        // Get all entries for the user, sorted by date descending
        List<Entry> entries = entryRepository.findAllByUserId(userId).stream()
                .sorted(Comparator.comparing(Entry::getDateCreated).reversed())
                .collect(Collectors.toList());

        if (entries.isEmpty()) {
            return 0;
        }

        int streak = 0;
        LocalDate today = LocalDate.now();
        LocalDate expectedDate = today;

        for (Entry entry : entries) {
            LocalDate entryDate = entry.getDateCreated().toLocalDate();

            // If entry is for the expected date → streak continues
            if (entryDate.equals(expectedDate)) {
                streak++;
                expectedDate = expectedDate.minusDays(1); // look for previous day next
            }
            // If entry is before the expected date → streak ends
            else if (entryDate.isBefore(expectedDate)) {
                break;
            }
            // If entry is after expected date (future or same day multiple entries), skip
        }

        return streak;
    }


}
