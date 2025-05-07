package ch.supsi.web.cardgames.model;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @ToString
public class Card {

    private int id;

    private String name;

    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    private String author;

    private MultipartFile image;
    private String imagePath;

    private CardCondition condition;

    private TypeOfCard type;

    public Card(int id, String name, String description, LocalDate date, String author, MultipartFile image, String imagePath, CardCondition condition, TypeOfCard type) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date = date;
        this.author = author;
        this.image = image;
        this.imagePath = imagePath;
        this.condition = condition;
        this.type = type;
    }
}
