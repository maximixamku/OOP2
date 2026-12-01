package main.java.org.example;

import java.util.List;

public record DiscardMove(List<Card> cards) implements Move {
}
