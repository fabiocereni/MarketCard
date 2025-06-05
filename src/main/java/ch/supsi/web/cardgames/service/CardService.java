package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService {

    @Autowired
    private CardRepository cardRepository;

    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    public Card getCardById(Long id) {
        return cardRepository.findById(id).orElse(null);
    }

    public void saveCard(Card card) {
        cardRepository.save(card);
    }

    public void deleteCard(Long idCard) {
        cardRepository.deleteById(idCard);
    }

    public void updateCard(Card newCard, Card oldCard) {
        oldCard.setName(newCard.getName());
        oldCard.setDescription(newCard.getDescription());
        oldCard.setDate(newCard.getDate());
        oldCard.setAuthor(newCard.getAuthor());
        oldCard.setCardCondition(newCard.getCardCondition());
        oldCard.setType(newCard.getType());
        oldCard.setImageData(newCard.getImageData());
        cardRepository.save(oldCard);
    }

}
