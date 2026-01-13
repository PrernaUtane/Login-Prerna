package com.example.App;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Important for passing the list to HTML
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class testController {

    // This "injects" the database connection into this controller
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/run")
    public String run() {
        return "NewFile";
    }

    @PostMapping("/submit")
    public String submit(
            @RequestParam("id") String id,
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            RedirectAttributes redirectAttributes) {

        // 1. Create a User object and SAVE it to the H2 database
        User newUser = new User(id, name, email);
        userRepository.save(newUser);

        // 2. Pass individual data to the redirect (for the "Welcome" message)
        redirectAttributes.addFlashAttribute("id", id);
        redirectAttributes.addFlashAttribute("name", name);
        redirectAttributes.addFlashAttribute("email", email);

        return "redirect:/success";
    }

    @GetMapping("/success")
    public String success(Model model) {
        // 3. Fetch EVERYONE from the database
        List<User> allUsers = userRepository.findAll();
        
        // 4. Send that list to the success.html page
        model.addAttribute("allUsers", allUsers);
        
        return "success";
    }
}