package main.java.org.example.phases;

import main.java.org.example.*;

import java.util.List;

/** Игра завершена. Ходы больше не принимаются. */
public class GameOverPhase implements GamePhase {

    @Override
    public List<GameEvent> handle(GameState state, Move move) {
        throw new InvalidMoveException("-");
    }

    @Override
    public String getName() {
        return "Игра окончена";
    }
}