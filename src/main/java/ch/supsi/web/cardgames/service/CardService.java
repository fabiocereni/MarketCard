package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.model.CardCondition;
import ch.supsi.web.cardgames.model.TypeOfCard;
import ch.supsi.web.cardgames.repository.CardRepository;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CardService {

    @Getter
    private final CardRepository cardRepository;

    @Value("${upload.path}")
    private String uploadPath;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    /*
    @PostConstruct
    public void init() {
        if (cardRepository.count() < 5) {
            try {
                cardRepository.save(new Card(null, "Red Eyes Black Dragon", "Red Eyes Black Dragon from Yu-Gi-Oh!.", new Date(), "Paso", Files.readAllBytes(Paths.get(uploadPath, "no-image-card.png")), CardCondition.MINT, TypeOfCard.YU_GI_OH));
                cardRepository.save(new Card(null, "Blue-Eyes White Dragon", "Most iconic Yu-Gi-Oh! card", new Date(), "Kaiba", Files.readAllBytes(Paths.get(uploadPath, "no-image-card.png")), CardCondition.MINT, TypeOfCard.YU_GI_OH));
                cardRepository.save(new Card(null, "Dark Magician", "Iconic spellcaster from Yu-Gi-Oh! with 2500 ATK and 2100 DEF. Shows the purple-robed magician wielding his staff, known for his powerful dark magic abilities.", new Date(), "Yugi", Files.readAllBytes(Paths.get(uploadPath, "no-image-card.png")), CardCondition.NEAR_MINT, TypeOfCard.YU_GI_OH));
                cardRepository.save(new Card(null, "Pikachu", "Holographic Pikachu from Pokemon", new Date(), "Ash", Files.readAllBytes(Paths.get(uploadPath, "no-image-card.png")), CardCondition.MINT, TypeOfCard.POKEMON));
                cardRepository.save(new Card(null, "Charizard", "Rare Charizard from Pokemon", new Date(), "Ash", Files.readAllBytes(Paths.get(uploadPath, "no-image-card.png")), CardCondition.NEAR_MINT, TypeOfCard.POKEMON));
            } catch (IOException e) {
                throw new RuntimeException("Failed to load initial card images", e);
            }
        }
    }*/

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
        Optional<Card> optionalCard = cardRepository.findById((long) oldCard.getId());
        if (optionalCard.isPresent()) {
            Card card = optionalCard.get();
            card.setName(newCard.getName());
            card.setDescription(newCard.getDescription());
            card.setDate(newCard.getDate());
            card.setType(newCard.getType());
            card.setCardCandition(newCard.getCardCandition());
            card.setImageData(newCard.getImageData());
            cardRepository.save(card);
        }
    }

}
