package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.service.CardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RequestMapping("/card")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping("/not-found")
    public String getCardNotFoundPage() {
        return "/card-not-found";
    }

    @GetMapping("/new")
    public String createCard(Model model) {
        model.addAttribute("card", new Card());
        return "cardSaleForm";
    }

    @PostMapping("/new")
    public String createCard(@ModelAttribute Card card, @RequestParam("image") MultipartFile imageFile) throws IOException {
        if (!imageFile.isEmpty()) {
            card.setImageData(imageFile.getBytes());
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
