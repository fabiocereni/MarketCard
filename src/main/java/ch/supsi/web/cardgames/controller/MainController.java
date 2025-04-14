package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.service.CardService;
import ch.supsi.web.cardgames.service.MainService;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;

@Controller
public class MainController {

    CardService cardService = new CardService();
    MainService mainService = new MainService();

    @GetMapping("/")
    public ResponseEntity<String> index() throws IOException {
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(this.mainService.printHTML(cardService.getCards()));
    }
    
    @GetMapping("/card/new")
    public ResponseEntity<Resource> newCard() {
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(this.mainService.getNewCard());
    }

    @PostMapping("/card/new")
    public String createNewCard(Card card) {
        this.cardService.saveCard(card);
        return "redirect:/";
    }

}
