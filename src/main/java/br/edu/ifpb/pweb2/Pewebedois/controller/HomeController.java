package br.edu.ifpb.pweb2.Pewebedois.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/login")
    public String login() {
        return "auth/login"; // Vai procurar o arquivo em templates/auth/login.html
    }

    @GetMapping("/home")
    public String home() {
        return "home"; // Vai procurar templates/home.html
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }
}