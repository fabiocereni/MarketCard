package ch.supsi.web.cardgames.model;

public enum CardCondition {
    MINT("#00FF00"),
    NEAR_MINT("#66FF66"),
    EXCELLENT("#99FF99"),
    GOOD("#CCCC00"),
    LIGHT_PLAYED("#FFCC00"),
    PLAYED("#FF9900"),
    POOR("#FF0000");

    private final String colorHex;

    CardCondition(String colorHex) {
        this.colorHex = colorHex;
    }

    public String getColorHex() {
        return colorHex;
    }
}
