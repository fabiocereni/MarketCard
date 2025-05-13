package ch.supsi.web.cardgames.model;

public enum TypeOfCard {
    POKEMON("#d49b00"),
    YU_GI_OH("#00e8aa"),
    DRAGON_BALL("#52ecf7"),
    OTHER("#fc65a9");

    private final String color;

    TypeOfCard(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }
}