package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.model.Cart;
import ch.supsi.web.cardgames.service.CardService;
import ch.supsi.web.cardgames.service.CartService;
import ch.supsi.web.cardgames.service.UserService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;

@Controller
@RequestMapping("/card")
public class CardController {

    private final CardService cardService;
    private final UserService userService;
    private final CartService cartService; // Aggiungi CartService

    public CardController(CardService cardService, UserService userService, CartService cartService) {
        this.cardService = cardService;
        this.userService = userService;
        this.cartService = cartService;
    }

    @GetMapping("/not-found")
    public String getCardNotFoundPage() {
        return "/card-not-found";
    }

    @GetMapping("/{idCard}")
    public String getCardDetailsPage(@PathVariable Long idCard, Model model) {
        Card card = cardService.getCardById(idCard);
        if (card == null) {
            return "redirect:/card/not-found";
        }

        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (principal instanceof org.springframework.security.core.userdetails.User) {
            User springUser = (User) principal;
            ch.supsi.web.cardgames.model.User loggedUser = this.userService.findUserByUsername(springUser.getUsername());

            if (loggedUser != null) {
                Cart userCart = cartService.getCartByUser(loggedUser);
                model.addAttribute("cart", userCart);
            }
        }

        model.addAttribute("card", card);
        return "cardDetails";
    }

    @GetMapping("/new")
    public String createCard(Model model) {
        model.addAttribute("card", new Card());
        return "cardSellForm";
    }

    @PostMapping("/new")
    public String createCard(@ModelAttribute Card card, @RequestParam("image") MultipartFile imageFile) throws IOException {
        if (!imageFile.isEmpty()) {
            card.setImageData(imageFile.getBytes());
        } else {
            card.setImageData(card.getDefaultImage());
        }

        User user = (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        ch.supsi.web.cardgames.model.User loggedUser = this.userService.findUserByUsername(user.getUsername());

        card.setOwnerUser(loggedUser);

        this.cardService.saveCard(card);
        return "redirect:/";
    }

    @GetMapping("/{cardId}/edit")
    public String getCardEditPage(@PathVariable long cardId, Model model) {
        Card card = cardService.getCardById(cardId);
        if (card == null) {
            return "redirect:/card/not-found";
        }
        model.addAttribute("card", card);
        return "editCardDetails";
    }

    @PostMapping("/{cardId}/edit")
    public String editCard(@PathVariable long cardId,
                           @ModelAttribute Card card,
                           @RequestParam("image") MultipartFile imageFile) throws IOException, ParseException {
        Card existingCard = cardService.getCardById(cardId);
        if (existingCard == null) {
            return "redirect:/card/not-found";
        }

        if (!imageFile.isEmpty()) {
            card.setImageData(imageFile.getBytes());
        } else {
            card.setImageData(existingCard.getImageData());
        }

        this.cardService.updateCard(card, existingCard);
        return "redirect:/card/" + cardId;
    }

    @GetMapping("/{cardId}/delete")
    public String deleteCard(@PathVariable Long cardId) {
        Card card = this.cardService.getCardById(cardId);
        if (card == null) {
            return "redirect:/not-found";
        }
        this.cardService.deleteCard(cardId);
        return "redirect:/";
    }

}
