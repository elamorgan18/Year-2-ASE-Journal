package uk.ac.cf.spring.ase_journal_project.entry;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class EntryController {

    private final EntryService entryService;


    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @GetMapping("/entries/module/{moduleName}")
    public String getEntriesByModule(@PathVariable String moduleName, Model model) {
        ModuleEnum module = ModuleEnum.valueOf(moduleName.toUpperCase().replace(" ", "_"));
        List<Entry> entries = entryService.getEntriesByModuleForUser(module);
        model.addAttribute("entries", entries);
        return "entry/module-entries :: moduleEntriesFragment";
    }

    @GetMapping("/create-entry")
    public String showCreateEntryForm(Model model) {
        Entry entry = new Entry(1L,"", null, null, "", "", null, null);

        model.addAttribute("entry", entry);
        model.addAttribute("modules", ModuleEnum.values());
        model.addAttribute("weeks", WeekEnum.values());
        model.addAttribute("confidences", ConfidenceEnum.values());
        return "entry/create-entry";
    }

    @PostMapping("/create-entry")
    public String createEntry(@Valid @ModelAttribute("entry") Entry entry, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            System.out.println("Validation failed!"); // just checking
            model.addAttribute("modules", ModuleEnum.values());
            model.addAttribute("weeks", WeekEnum.values());
            model.addAttribute("confidences", ConfidenceEnum.values());
            return "entry/create-entry";
        }

        entryService.addEntry(entry);
        return "redirect:/journal";
    }

    @GetMapping("/view-entries")
    public String viewEntries(Model model) {
        List<Entry> entries = entryService.getEntriesForCurrentUser();
        model.addAttribute("entries", entries);
        return "entry/view-entries";
    }


//    @GetMapping("/single-entry/{id}")
//    public String viewEntryById(@PathVariable Long id, HttpServletRequest request, Model model) {
//        Entry entry = entryService.getEntryById(id);
//        model.addAttribute("entry", entry);
//
//        // check where the user came from (back link to work)
//        String referer = request.getHeader("Referer");
//
//        String backLink = "/view-entries";
//
//        if (referer != null && referer.contains("/journal")) {
//            backLink = referer;
//        }
//
//        model.addAttribute("backLink", backLink);
//        return "entry/view-single-entry";
//    }

    @GetMapping("/single-entry/{id}")
    public String viewEntryById(@PathVariable Long id, HttpServletRequest request, Model model) {
        Entry entry = entryService.getEntryById(id);
        model.addAttribute("entry", entry);

        // Get the Referer to determine where the user came from
        String referer = request.getHeader("Referer");
        String backLink = "/view-entries"; // default

        // If the user came from /journal, remember that in the session
        if (referer != null && referer.contains("/journal")) {
            request.getSession().setAttribute("lastPage", "/journal");
            backLink = "/journal";
        }
        // If session remembers last page, use it
        else if (request.getSession().getAttribute("lastPage") != null) {
            backLink = (String) request.getSession().getAttribute("lastPage");
        }

        model.addAttribute("backLink", backLink);
        return "entry/view-single-entry";
    }



//    @GetMapping("/single-entry/edit/{id}")
//    public String showEditEntryForm(@PathVariable Long id, HttpServletRequest request, Model model) {
//        Entry entry = entryService.getEntryById(id);
//        model.addAttribute("entry", entry);
//        model.addAttribute("modules", ModuleEnum.values());
//        model.addAttribute("weeks", WeekEnum.values());
//        model.addAttribute("confidences", ConfidenceEnum.values());
//
//        // Determine where the user came from (for Cancel button)
//        String referer = request.getHeader("Referer");
//        String backLink = "/view-entries"; // default
//
//        if (referer != null && referer.contains("/journal")) {
//            backLink = referer;
//        }
//
//        model.addAttribute("backLink", backLink);
//
//        return "entry/edit-single-entry";
//    }

    @GetMapping("/single-entry/edit/{id}")
    public String showEditEntryForm(@PathVariable Long id, HttpServletRequest request, Model model) {
        Entry entry = entryService.getEntryById(id);
        model.addAttribute("entry", entry);
        model.addAttribute("modules", ModuleEnum.values());
        model.addAttribute("weeks", WeekEnum.values());
        model.addAttribute("confidences", ConfidenceEnum.values());

        String referer = request.getHeader("Referer");
        String backLink = "/view-entries"; // default

        if (referer != null && referer.contains("/journal")) {
            request.getSession().setAttribute("lastPage", "/journal");
            backLink = "/journal";
        }
        else if (request.getSession().getAttribute("lastPage") != null) {
            backLink = (String) request.getSession().getAttribute("lastPage");
        }

        model.addAttribute("backLink", backLink);
        return "entry/edit-single-entry";
    }



    @PostMapping("/edit-entry/{id}")
    public String updateEntry(
            @PathVariable Long id,
            @Valid @ModelAttribute("entry") Entry updatedEntry,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("modules", ModuleEnum.values());
            model.addAttribute("weeks", WeekEnum.values());
            model.addAttribute("confidences", ConfidenceEnum.values());
            return "entry/edit-single-entry";
        }

        entryService.updateEntry(id, updatedEntry);
        return "redirect:/single-entry/" + id;
    }


//    @PostMapping("/delete-entry/{id}")
//    public String deleteEntry(@PathVariable Long id) {
//        entryService.deleteEntry(id);
//        return "redirect:/view-entries";
//    }

    @PostMapping("/delete-entry/{id}")
    public String deleteEntry(@PathVariable Long id, HttpServletRequest request) {
        entryService.deleteEntry(id);

        // Default redirect
        String redirectUrl = "/view-entries";

        // If the user originally came from /journal, go back there
        Object lastPage = request.getSession().getAttribute("lastPage");
        if (lastPage != null && lastPage.equals("/journal")) {
            redirectUrl = "/journal";
        }

        return "redirect:" + redirectUrl;
    }

}
