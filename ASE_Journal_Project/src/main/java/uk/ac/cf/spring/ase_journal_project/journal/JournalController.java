package uk.ac.cf.spring.ase_journal_project.journal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;

@Controller
public class JournalController {


    @GetMapping("/journal")
    public String journal(Model model) {
        model.addAttribute("modules", ModuleEnum.values());
        model.addAttribute("currentPath", "/journal");
        return "journal/home";
    }

    @GetMapping("/admin/home")
    public String adminHome(Model model) {
        model.addAttribute("currentPath", "/admin/home");
        return "journal/admin-home";
    }
}
