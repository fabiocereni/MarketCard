package ch.supsi.web.cardgames.model;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Getter @Setter @NoArgsConstructor @ToString
public class Card {

    private int id;

    private String name;

    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;

    private String author;

    private String imagePath;

    private CardCondition condition;

    private TypeOfCard type;

    public Card(int id, String name, String description, Date date, String author, String imagePath , CardCondition condition, TypeOfCard type) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date = date;
        this.author = author;
        this.condition = condition;
        this.type = type;
        this.imagePath = imagePath;
    }
}
