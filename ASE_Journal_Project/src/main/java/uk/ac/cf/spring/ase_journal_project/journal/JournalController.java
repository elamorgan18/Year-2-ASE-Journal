package uk.ac.cf.spring.ase_journal_project.journal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class JournalController {


    @GetMapping("/journal")
    public String journal() {
        return "home";
    }
}
