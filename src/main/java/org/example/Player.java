package main.java.org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Player {

    private final String name;
    private final List<Card> hand = new ArrayList<>();

    private int score;
    private int bolts;
    private int declaredBid;

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Card> getHand() {
        return Collections.unmodifiableList(hand);
    }

    public int getScore() {
        return score;
    }

    public int getBolts() {
        return bolts;
    }

    public int getDeclaredBid() {
        return declaredBid;
    }

    public void addCard(Card card) {
        hand.add(Objects.requireNonNull(card, "card"));
    }

    public void addCards(List<Card> cards) {
        for (Card c : cards) {
            addCard(c);
        }
    }

    public boolean removeCard(Card card) {
        return hand.remove(card);
    }

    public void clearHand() {
        hand.clear();
    }

    public boolean hasCard(Card card) {
        return hand.contains(card);
    }

    /** Есть ли в руке хотя бы одна карта указанной масти. */
    public boolean hasSuit(Suit suit) {
        for (Card c : hand) {
            if (c.getSuit() == suit) {
                return true;
            }
        }
        return false;
    }

    /** Есть ли в руке марьяж (король и дама) указанной масти. */
    public boolean hasMarriage(Suit suit) {
        boolean hasKing = false;
        boolean hasQueen = false;
        for (Card c : hand) {
            if (c.getSuit() == suit && c.getRank() == Rank.KING) {
                hasKing = true;
            }
            if (c.getSuit() == suit && c.getRank() == Rank.QUEEN) {
                hasQueen = true;
            }
        }
        return hasKing && hasQueen;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public void subtractScore(int points) {
        this.score -= points;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void incrementBolts() {
        this.bolts++;
    }

    public void resetBolts() {
        this.bolts = 0;
    }

    public void setDeclaredBid(int bid) {
        this.declaredBid = bid;
    }

    @Override
    public String toString() {
        return name;
    }
}