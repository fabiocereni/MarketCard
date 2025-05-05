package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.model.Card;
import ch.supsi.web.cardgames.model.CardCondition;
import ch.supsi.web.cardgames.model.TypeOfCard;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class CardService {

    @Getter
    private final List<Card> listCards = new ArrayList<>();

    @Value("${upload.path}")
    private String uploadPath;

    @PostConstruct
    public void init() {
        if (listCards.isEmpty()) {
            listCards.add(new Card(UUID.randomUUID().hashCode(),"bulbasaur", "Holographic Pikachu V card featuring the iconic electric Pokémon with enhanced attacks and 170 HP. Shows Pikachu surrounded by lightning bolts with vibrant yellow artwork.", new Date(), "Ash", "/images/bulbasaur.png", CardCondition.MINT, TypeOfCard.POKEMON));
            listCards.add(new Card(UUID.randomUUID().hashCode(),"charmander", "Rare Charizard card from the Pokémon 151 collection depicting the fire dragon with spread wings and blazing flame tail. Features high HP and the powerful 'Royal Blaze' attack", new Date(), "Ash","/images/charmander.png",CardCondition.NEAR_MINT, TypeOfCard.POKEMON));
        }
    }

    public Card getCardById(int id) {
        return listCards.stream().filter(card -> card.getId() == id).findFirst().orElse(null);
    }

    public void saveCard(Card card) {
        card.setImagePath("/images/bulbasaur.png");
        listCards.add(card);
    }

    public void deleteCard(int idCard) {
        this.listCards.removeIf(card -> card.getId() == idCard);
    }

    public void updateCard(Card newCard, Card oldCard) {
        this.listCards.stream()
                .filter(card -> card.getId() == oldCard.getId())
                .findFirst()
                .ifPresent(card -> {
                    card.setName(newCard.getName());
                    card.setDescription(newCard.getDescription());
                    card.setDate(newCard.getDate());
                    card.setAuthor(newCard.getAuthor());
                    card.setCondition(newCard.getCondition());
                    card.setType(newCard.getType());
                });
    }

    public String saveImage(MultipartFile file) {
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path path = Paths.get(uploadPath, fileName);

        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "/images/" + fileName;
    }
}
