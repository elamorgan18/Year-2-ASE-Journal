package uk.ac.cf.spring.ase_journal_project.entry;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EntryController {

    @GetMapping("/create-entry")
    public String createEntry() {
        return "entry/create-entry";
    }
}
