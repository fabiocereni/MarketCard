package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.model.User;
import ch.supsi.web.cardgames.service.CardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class MainController {

    private final CardService cardService = new CardService();

    @GetMapping("/")
    public String getHomePage(Model model) {
        model.addAttribute("cards", cardService.getListCards());
        return "index";
    }
    @GetMapping("card/{id}")
    public String getCard(@PathVariable("id") int id, Model model){
        Card card=cardService.getCardById(id);
        if(card==null)
            return "redirect:/";
        model.addAttribute("card",card);
        return "infoCard";
    }

    @GetMapping("/card/new")
    public String newCard(Model model) {
        return "cardSaleForm";
    }

    @GetMapping("/card/{id}/edit")
    public String editCard(@PathVariable int id, Model model) {
        Card card = cardService.getCardById(id);
        if(card==null)
            return "redirect:/";
        model.addAttribute("card", card);
        return "editCard";
    }

    @GetMapping("/card/{id}/delete")
    public String deleteCard(@PathVariable int id, Model model) {
        cardService.deleteCard(id);
        return "redirect:/";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/card/{id}/edit")
    public String updateCard(@PathVariable int id, @ModelAttribute Card card) {
        cardService.updateCard(id, card);
        return "redirect:/";
    }


    @PostMapping("/card/new")
    public String createCard(@ModelAttribute Card card) {
        cardService.saveCard(card);
        System.out.println(cardService.getListCards());
        return "redirect:/";
    }

    @PostMapping("/api/card/new")
    public ResponseEntity<Card> createCardAPI(@RequestBody Card card) {
        cardService.saveCard(card);
        return new ResponseEntity<>(card, HttpStatus.CREATED);
    }

}
