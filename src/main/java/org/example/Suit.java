package main.java.org.example;

public enum Suit {
    SPADES("пики", false),
    CLUBS("трефы", false),
    DIAMONDS("бубны", true),
    HEARTS("черви", true);

    private final String russianName;
    private final boolean red;

    Suit(String russianName, boolean red) {
        this.russianName = russianName;
        this.red = red;
    }

    public String getRussianName() {
        return russianName;
    }

    public boolean isRed() {
        return red;
    }
}