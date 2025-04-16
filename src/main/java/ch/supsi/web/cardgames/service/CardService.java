package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.model.Card;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Getter
@Service
public class CardService {

    private int idCard = 0;
    private final List<Card> listCards = new ArrayList<>();

    public void saveCard(Card card) {
        card.setId(idCard);
        listCards.add(card);
        idCard++;
    }

    public void deleteCard(int idCard) {
        Card card = listCards.get(idCard);
        if (card != null) {
            listCards.remove(card);
        }
    }

    public Card updateCard(Card card) {
        Card old = listCards.get(card.getId());
        if (old != null) {
            listCards.set(card.getId(), card);
            return old;
        }
        return null;
    }

    public Card getCardById(int id) {
        return listCards.get(id);
    }
}
