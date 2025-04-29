package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.model.Card;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CardService {

    private final List<Card> listCards = new ArrayList<>();

    public List<Card> getListCards() {
        return listCards;
    }

    public void saveCard(Card card) {
        card.setId(IDCardGenerator.generateId());
        listCards.add(card);
    }

    public void deleteCard(int idCard) {
        listCards.removeIf(card -> card.getId() == idCard);
    }

    public void updateCard(int idCard, Card upCard) {
        Card card = getCardById(idCard);
        if (card != null) {
            card.setName(upCard.getName());
            card.setDescription(upCard.getDescription());
            card.setCondition(upCard.getCondition());
            card.setTypeOfCard(upCard.getTypeOfCard());
            card.setImageOfCard(upCard.getImageOfCard());
        }
    }

    public Card getCardById(int id) {
        return listCards.stream().filter(card -> card.getId() == id).findFirst().orElse(null);
    }
}
