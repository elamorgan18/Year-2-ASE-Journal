package uk.ac.cf.spring.ase_journal_project.entry;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EntryController {

    private final EntryService entryService;

    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @GetMapping("/create-entry")
    public String showCreateEntryForm(Model model) {
        model.addAttribute("entry", new Entry());
        model.addAttribute("modules", ModuleEnum.values());
        model.addAttribute("weeks", WeekEnum.values());
        model.addAttribute("confidences", ConfidenceEnum.values());
        return "entry/create-entry";
    }

    @PostMapping("/create-entry")
    public String createEntry(@ModelAttribute Entry entry) {
        entryService.addEntry(entry);
        return "redirect:/journal";
    }
}
