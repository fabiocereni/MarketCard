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

    private byte[] imageData;

    private CardCondition condition;

    private TypeOfCard type;

    public Card(int id, String name, String description, LocalDate date, String author, byte[] imageData, CardCondition condition, TypeOfCard type) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date = date;
        this.author = author;
        this.imageData = imageData;
        this.condition = condition;
        this.type = type;
    }

    public String getBase64Image() {
        if (imageData == null) {
            return "";
        }
        return "data:image/jpeg;base64," + java.util.Base64.getEncoder().encodeToString(imageData);
    }


}
