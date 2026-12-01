package main.java.org.example;

import java.util.Objects;

public final class Card {

    private final Suit suit;
    private final Rank rank;

    public Card(Suit suit, Rank rank) {
        this.suit = Objects.requireNonNull(suit, "suit");
        this.rank = Objects.requireNonNull(rank, "rank");
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    public int getPoints() {
        return rank.getPoints();
    }

    @Override
    public String toString() {
        return rank.getName() + suit.getName();
    }
}