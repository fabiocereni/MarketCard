package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.service.CardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MainController {

    private final CardService cardService;

    public MainController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping("/")
    public String getHomePage(Model model) {
        model.addAttribute("cards", cardService.getListCards());
        return "index";
    }

    @GetMapping("/api/cards")
    @ResponseBody
    public List<Card> index() {
        return cardService.getListCards();
    }

    @GetMapping("/register")
    public String getRegisterPage(){
        return "register";
    }

}
