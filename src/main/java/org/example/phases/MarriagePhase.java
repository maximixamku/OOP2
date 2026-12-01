package main.java.org.example.phases;

import main.java.org.example.GameEvent;
import main.java.org.example.GamePhase;
import main.java.org.example.GameState;
import main.java.org.example.Move;

import java.util.List;

/** Объявление марьяжей. Реализация — шаг 3. */
public class MarriagePhase implements GamePhase {

    @Override
    public List<GameEvent> handle(GameState state, Move move) {
        return List.of();
    }

    @Override
    public String getName() {
        return "Марьяжи";
    }
}