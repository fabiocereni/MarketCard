package ch.supsi.web.cardgames.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Base64;
import java.util.Date;
import java.util.Objects;

@Getter @Setter @ToString
@Entity
@Table
public class Card {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @Column(columnDefinition = "LONGBLOB")
    private byte[] imageData;

    @Enumerated(EnumType.STRING)
    private CardCondition cardCondition;

    @Enumerated(EnumType.STRING)
    private TypeOfCard type;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "owner_user_id")
    private User ownerUser;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

    public Card() {
    }

    public Card(String name, String description, LocalDate date, byte[] imageData, CardCondition cardCondition, TypeOfCard type, User ownerUser, BigDecimal price) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.imageData = imageData == null ? getDefaultImage() : imageData;
        this.cardCondition = cardCondition;
        this.type = type;
        this.ownerUser = ownerUser;
        this.price = price;
    }

    public byte[] getDefaultImage() {
        String path = switch (type) {
            case POKEMON -> "static/image/retro-pokemon.jpg";
            case DRAGON_BALL, OTHER -> "static/image/no-found-retro.jpg";
            case YU_GI_OH -> "static/image/retro-yugioh.jpg";
        };
        try {
            return Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream(path)).readAllBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getBase64Image() {
        if (imageData == null) {
            return "";
        }
        return "data:image/jpeg;base64," + Base64.getEncoder().encodeToString(imageData);
    }

}
