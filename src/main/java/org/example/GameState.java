package main.java.org.example;

import java.util.List;
import java.util.Random;

public class GameState {

    public static final int TARGET_SCORE = 1000;
    public static final int BARRIER_SCORE = 880;
    public static final int BOLTS_LIMIT = 3;
    public static final int BOLTS_PENALTY = 120;

    private final Random random;
    private final List<Player> players;

    private Deck deck;
    private List<Card> prikup;
    private Suit trump;
    private int roundNumber;

    public GameState(long seed) {
        this.random = new Random(seed);
        this.players = List.of(
                new Player("Игрок 1"),
                new Player("Игрок 2"),
                new Player("Игрок 3")
        );
        this.deck = new Deck(this.random);
        this.roundNumber = 1;
    }

    public Random getRandom() {
        return random;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Deck getDeck() {
        return deck;
    }

    public void setDeck(Deck deck) {
        this.deck = deck;
    }

    public void setTrump(Suit trump) {
        this.trump = trump;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public void incrementRound() {
        this.roundNumber++;
    }
}