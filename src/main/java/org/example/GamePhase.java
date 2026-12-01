package main.java.org.example;

import java.util.List;

public interface GamePhase {

    List<GameEvent> handle(GameState state, Move move);

    String getName();
}
