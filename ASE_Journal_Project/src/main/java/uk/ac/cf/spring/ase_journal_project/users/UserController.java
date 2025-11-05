package uk.ac.cf.spring.ase_journal_project.users;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/create-user")
    public String createUserForm(Model model) {
        model.addAttribute("user", new User(null, null, null));
        return "users/create-user";
    }

//    @PostMapping("/create-user")
//    public String createUserSubmit(@Valid @ModelAttribute("user") User user,
//                                   BindingResult bindingResult,
//                                   Model model) {
//        if (bindingResult.hasErrors()) {
//            System.out.println("Validation Failed");
//            return "users/create-user";
//        }
//
//        userService.addUser(user);
//        return "redirect:/journal";
//    }

    @PostMapping("/create-user")
    public String createUserSubmit(@Valid @ModelAttribute("user") User user,
                                   BindingResult bindingResult,
                                   Model model) {
        // 1. Check for basic validation errors (e.g., @Valid annotations on the User object)
        if (bindingResult.hasErrors()) {
            System.out.println("Form Validation Failed");
            return "users/create-user";
        }

        try {
            // 2. Attempt to save the user, which includes encoding the password and setting roles
            userService.addUser(user);
            // Success redirect
            return "redirect:/journal";

        } catch (UserServiceImpl.UserServiceException e) {
            // 3. Catch the custom exception thrown when a unique constraint is violated (duplicate username)
            System.out.println("Registration Failed: " + e.getMessage());

            // Add a field error to 'username' so Thymeleaf displays the message under that field
            // The message comes directly from the exception: "This username is already taken..."
            bindingResult.rejectValue("username", "user.username.duplicate", e.getMessage());

            // Return the form view to display the error message and repopulate fields
            return "users/create-user";
        }
    }
}
