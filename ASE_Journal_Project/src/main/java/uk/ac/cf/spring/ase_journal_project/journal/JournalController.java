package uk.ac.cf.spring.ase_journal_project.journal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class JournalController {


    @GetMapping("/journal")
    public String journal() {
        return "journal/home";
    }

    @GetMapping("/admin/home")
    public String adminHome() {
        return "journal/admin-home";
    }
}
