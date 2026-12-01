package main.java.org.example;

import main.java.org.example.phases.DealPhase;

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

    private int currentPlayerIndex;
    private int auctionWinnerIndex;
    private int currentBid;

    private GamePhase currentPhase;

    public GameState(long seed) {
        this.random = new Random(seed);
        this.players = List.of(
                new Player("Игрок 1"),
                new Player("Игрок 2"),
                new Player("Игрок 3")
        );
        this.deck = new Deck(this.random);
        this.roundNumber = 1;
        this.currentPhase = new DealPhase();
        this.currentPlayerIndex = 0;
        this.auctionWinnerIndex = -1;
        this.currentBid = 0;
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

    public Suit getTrump() {
        return trump;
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

    public GamePhase getCurrentPhase() {
        return currentPhase;
    }

    public void setCurrentPhase(GamePhase phase) {
        this.currentPhase = phase;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public void setCurrentPlayerIndex(int i) {
        this.currentPlayerIndex = i;
    }

    public int getAuctionWinnerIndex() {
        return auctionWinnerIndex;
    }

    public void setAuctionWinnerIndex(int i) {
        this.auctionWinnerIndex = i;
    }

    public int getCurrentBid() {
        return currentBid;
    }

    public void setCurrentBid(int b) {
        this.currentBid = b;
    }

    public List<Card> getPrikup() {
        return prikup;
    }

    public void setPrikup(List<Card> prikup) {
        this.prikup = prikup;
    }
}