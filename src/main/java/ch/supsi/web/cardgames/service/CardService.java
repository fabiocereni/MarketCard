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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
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

    public Card getCardById(int id) {
        return listCards.stream().filter(card -> card.getId() == id).findFirst().orElse(null);
    }

    public void saveCard(Card card) {
        card.setId(UUID.randomUUID().hashCode());
        card.setImagePath(card.getImagePath());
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
        String uploadDir = "src/main/resources/static/image";
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(file.getInputStream(), uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

            // 🔥 Questo è il path visibile dal browser!
            return "/image/" + fileName;

        } catch (IOException e) {
            throw new RuntimeException("Errore nel salvataggio immagine", e);
        }
    }
}
