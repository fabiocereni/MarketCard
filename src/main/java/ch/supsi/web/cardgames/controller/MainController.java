package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.service.CardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    private final CardService cardService;

    public MainController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("cards", this.cardService.getAllCards());
        return "index";
    }

    @GetMapping("/register")
    public String getRegisterPage(){
        return "register";
    }


}
