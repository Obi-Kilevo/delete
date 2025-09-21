//package com.obi.delete;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/masai")
//public class UsersController {
//
//    private final UsersRepository usersRepository;
//
//    public UsersController(UsersRepository usersRepository) {
//        this.usersRepository = usersRepository;
//    }
//
//    @GetMapping
//    public String showForm(Model model) {
//        model.addAttribute("user", new UsersEntity());
//        return "me/index";
//    }
//
//    @PostMapping
//    public String saveUser(@ModelAttribute("user") UsersEntity user) {
//        usersRepository.save(user);
//        return "redirect:/masai";
//    }
//}


package com.obi.delete;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/masai")
public class UsersController {

    private final UsersRepository usersRepository;

    public UsersController(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("user", new UsersEntity());
        return "me/index";
    }

    @PostMapping
    public String saveUser(@ModelAttribute("user") UsersEntity user, Model model) {
        usersRepository.save(user);
        model.addAttribute("message", "User saved successfully!");
        return "me/success";
    }
}
