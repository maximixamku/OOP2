package main.java.org.example;

public enum Suit {
    SPADES("пики", false),
    CLUBS("трефы", false),
    DIAMONDS("бубны", true),
    HEARTS("черви", true);

    private final String Name;
    private final boolean red;

    Suit(String Name, boolean red) {
        this.Name = Name;
        this.red = red;
    }

    public String getName() {
        return Name;
    }

    public boolean isRed() {
        return red;
    }
}