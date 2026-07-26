package it.uniroma3.footballtournament.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;


import it.uniroma3.footballtournament.model.User;
import it.uniroma3.footballtournament.service.UserService;



@Controller
public class UserController {


    private final UserService userService;

    private final PasswordEncoder passwordEncoder;



    public UserController(UserService userService,
                          PasswordEncoder passwordEncoder) {

        this.userService = userService;
        this.passwordEncoder = passwordEncoder;

    }




    /*
       Pagina registrazione
     */

    @GetMapping("/register")
    public String showRegisterForm(Model model) {


        model.addAttribute("user", new User());


        return "register";

    }




    /*
       Salvataggio nuovo utente
     */

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {


        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );


        user.setRole("USER");


        userService.save(user);


        return "redirect:/login";

    }


}