package uk.ac.cf.spring.ase_journal_project.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_journal_project.entry.EntryService;
import uk.ac.cf.spring.ase_journal_project.entry.ModuleEnum;
import uk.ac.cf.spring.ase_journal_project.users.UserService;

@Controller
public class JournalController {

    private final EntryService entryService;
    private final UserService userService;

    public JournalController(EntryService entryService, UserService userService) {
        this.entryService = entryService;
        this.userService = userService;
    }


    @GetMapping("/journal")
    public String journal(Model model) {
        model.addAttribute("modules", ModuleEnum.values());
        model.addAttribute("currentPath", "/journal");
        // Get the logged-in user’s ID
        Long userId = userService.getCurrentUserId();

        // Calculate their streak based on entry dates
        int streak = entryService.getCurrentStreakForUser(userId);

        // Add it to the model so the view can show it
        model.addAttribute("streak", streak);
        return "journal/home";
    }

    @GetMapping("/admin/home")
    public String adminHome(Model model) {
        model.addAttribute("currentPath", "/admin/home");
        return "journal/admin-home";
    }
}
