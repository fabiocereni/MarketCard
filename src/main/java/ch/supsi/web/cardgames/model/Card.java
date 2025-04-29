package ch.supsi.web.cardgames.model;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Card {

    private int id;
    private String name;
    private String description;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private String author;
    private CardCondition condition;
    private TypeOfCard typeOfCard;
    private String imageOfCard;

    public Card(String name, String description, Date date, String author, CardCondition condition, TypeOfCard typeOfCard, String imageOfCard) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.author = author;
        this.condition = condition;
        this.typeOfCard = typeOfCard;
        this.imageOfCard = imageOfCard;
    }
}
