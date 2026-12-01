package main.java.org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {

    private final List<Card> cards;
    private final Random random;

    public Deck(long seed) {
        this(new Random(seed));
    }

    public Deck(Random random) {
        this.random = random;
        this.cards = new ArrayList<>(24);
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }
        Collections.shuffle(cards, this.random);
    }

    public int size() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public Card draw() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("Колода пуста");
        }
        return cards.remove(cards.size() - 1);
    }

    public List<Card> draw(int n) {
        if (n < 0 || n > cards.size()) {
            throw new IllegalArgumentException("Нельзя взять " + n + " карт, в колоде " + cards.size());
        }
        List<Card> result = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            result.add(draw());
        }
        return result;
    }

    public List<Card> getCards() {
        return List.copyOf(cards);
    }
}