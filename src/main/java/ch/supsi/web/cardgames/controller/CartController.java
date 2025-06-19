package ch.supsi.web.cardgames.controller;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.model.Cart;
import ch.supsi.web.cardgames.model.User;
import ch.supsi.web.cardgames.service.CardService;
import ch.supsi.web.cardgames.service.CartService;
import ch.supsi.web.cardgames.service.UserService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final CardService cardService;
    private final UserService userService;

    public CartController(CartService cartService, CardService cardService, UserService userService) {
        this.cartService = cartService;
        this.cardService = cardService;
        this.userService = userService;
    }

    @GetMapping("/add/{cardId}")
    public String addCardToCart(@PathVariable Long cardId) {
        Card card = cardService.getCardById(cardId);
        if (card == null) {
            return "redirect:/card/not-found";
        }

        org.springframework.security.core.userdetails.User principal =
                (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User loggedUser = userService.findUserByUsername(principal.getUsername());

        cartService.addCard(loggedUser, card);
        return "redirect:/card/" + cardId;
    }

    @GetMapping("/remove/{cardId}")
    public String removeCardFromCart(@PathVariable Long cardId) {
        Card card = cardService.getCardById(cardId);
        if (card == null) {
            return "redirect:/card/not-found";
        }

        org.springframework.security.core.userdetails.User principal =
                (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User loggedUser = userService.findUserByUsername(principal.getUsername());

        cartService.removeCard(loggedUser, card);
        return "redirect:/card/" + cardId;
    }

    @GetMapping("/removeCard/{cardId}")
    public String removeCardFromCartRedirectCart(@PathVariable Long cardId) {
        Card card = cardService.getCardById(cardId);
        if (card == null) {
            return "redirect:/card/not-found";
        }

        org.springframework.security.core.userdetails.User principal =
                (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User loggedUser = userService.findUserByUsername(principal.getUsername());

        cartService.removeCard(loggedUser, card);
        return "redirect:/cart";
    }

    @GetMapping("")
    public String showCart(Model model) {
        org.springframework.security.core.userdetails.User principal =
                (org.springframework.security.core.userdetails.User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User loggedUser = userService.findUserByUsername(principal.getUsername());

        Cart cart = cartService.getCartByUser(loggedUser);
        List<Card> cardsInCart = cart != null ? cart.getCards() : Collections.emptyList();
        BigDecimal totalPrice = cardsInCart.stream()
                .map(Card::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        /*
        double totalPrice = cardsInCart.stream()
                .map(Card::getPrice)              // Stream<BigDecimal>
                .mapToDouble(BigDecimal::doubleValue)  // convert each BigDecimal to double
                .sum();
        */

        model.addAttribute("cart", cardsInCart);
        model.addAttribute("totalPrice", totalPrice);

        return "shoppingCart";
    }

}
