package ch.supsi.web.cardgames.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter @ToString(exclude = "user") @AllArgsConstructor @NoArgsConstructor
@Entity
@Table(name = "carts")
public class Cart {

    @Id
    @GeneratedValue
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User owner;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        card.setCart(this);
        cards.add(card);
    }

    public void removeCard(Card card) {
        card.setCart(null);
        cards.remove(card);
    }

    public boolean isInCart(Long cardId) {
        return cards.stream().anyMatch(card -> card.getId().equals(cardId));
    }

}
