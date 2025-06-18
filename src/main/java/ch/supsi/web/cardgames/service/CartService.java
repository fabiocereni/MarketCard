package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.model.Cart;
import ch.supsi.web.cardgames.model.User;
import ch.supsi.web.cardgames.repository.CartRepository;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public Cart getCartByUser(User user) {
        Cart cart = user.getCart();
        if (cart == null) {
            cart = new Cart();
            cart.setOwner(user);
            user.setCart(cart);
            cartRepository.save(cart);
        }
        return cart;
    }

    public void addCard(User user, Card card) {
        if (card.getCart() != null) {
            return;
        }

        Cart cart = getCartByUser(user);
        card.setCart(cart);
        cart.addCard(card);
        cartRepository.save(cart);
    }

    public void removeCard(User user, Card card) {
        Cart cart = getCartByUser(user);
        if (card.getCart() != null && card.getCart().equals(cart)) {
            cart.removeCard(card);
            cartRepository.save(cart);
        }
    }


}
