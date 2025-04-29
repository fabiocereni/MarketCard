package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.model.TypeOfCard;
import ch.supsi.web.cardgames.service.CardService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import java.lang.reflect.Type;
import java.util.Date;


public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping("/")
    public String listCards(Model model) {
        model.addAttribute("cards", cardService.getListCards());
        return "index";
    }

    @GetMapping("/card/new")
    public String createCard(@ModelAttribute Card card) {
        card.setDate(new Date());
        card.setAuthor("NONE");
        cardService.saveCard(card);
        return "redirect:/";
    }

    @GetMapping("/card/{id}/delete")
    public String deleteCard(@PathVariable String id) {
        cardService.deleteCard(Integer.parseInt(id));
        return "redirect:/";
    }




}
