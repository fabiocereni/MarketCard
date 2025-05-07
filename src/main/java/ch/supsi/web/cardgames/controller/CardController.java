package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.service.CardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping("/not-found")
    public String getCardNotFoundPage() {
        return "/card-not-found";
    }

    @GetMapping("/card/new")
    public String createCard(Model model) {
        model.addAttribute("card", new Card());
        return "cardSaleForm";
    }

    @PostMapping("/card/new")
    public String createCard(Card card) {
        if (card.getImage() != null && !card.getImage().isEmpty()) {
            String imagePath = cardService.saveImage(card.getImage());
            card.setImagePath(imagePath);
        }
        this.cardService.saveCard(card);
        return "redirect:/";
    }

    @GetMapping("/{cardId}/delete")
    public String deleteCard(@PathVariable int cardId) {
        Card card = this.cardService.getCardById(cardId);
        if (card == null) {
            return "redirect:/not-found";
        }
        this.cardService.deleteCard(cardId);
        return "redirect:/";
    }

    @GetMapping("/{cardId}")
    public String getCardDetailsPage(@PathVariable int cardId, Model model){
        Card card = cardService.getCardById(cardId);
        if(card == null){
            return "redirect:/card/not-found";
        }
        model.addAttribute("card", card);
        return "cardDetails";
    }

}
