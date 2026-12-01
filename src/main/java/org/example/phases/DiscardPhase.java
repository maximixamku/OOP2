package main.java.org.example.phases;

import main.java.org.example.GameEvent;
import main.java.org.example.GamePhase;
import main.java.org.example.GameState;
import main.java.org.example.Move;

import java.util.List;

/** Снос трёх карт. Реализация — шаг 3. */
public class DiscardPhase implements GamePhase {

    @Override
    public List<GameEvent> handle(GameState state, Move move) {
        return List.of();
    }

    @Override
    public String getName() {
        return "Снос";
    }
}