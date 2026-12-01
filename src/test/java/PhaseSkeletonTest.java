package test.java;

import main.java.org.example.*;
import main.java.org.example.phases.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;


import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertSame;

class PhaseSkeletonTest {

    @Test
    void initialStateIsDealPhase() {
        GameState state = new GameState(42L);
        assertInstanceOf(DealPhase.class, state.getCurrentPhase());
    }

    @Test
    void phaseCanBeSwitched() {
        GameState state = new GameState(42L);
        GamePhase next = new BiddingPhase();
        state.setCurrentPhase(next);
        assertSame(next, state.getCurrentPhase());
    }

    @Test
    void stubPhaseReturnsEmptyEvents() {
        GameState state = new GameState(42L);
        List<GameEvent> events = state.getCurrentPhase()
                .handle(state, new PassMove());
        assertEquals(List.of(), events);
    }

    @Test
    void gameOverPhaseRejectsMove() {
        GameState state = new GameState(42L);
        state.setCurrentPhase(new GameOverPhase());
        assertThrows(InvalidMoveException.class,
                () -> state.getCurrentPhase().handle(state, new PassMove()));
    }

    @Test
    void allPhasesHaveNames() {
        GamePhase[] phases = {
                new DealPhase(), new BiddingPhase(), new DiscardPhase(),
                new MarriagePhase(), new TrickPhase(), new ScoringPhase(),
                new GameOverPhase()
        };
        for (GamePhase p : phases) {
            assertInstanceOf(String.class, p.getName());
        }
    }

    @Test
    void dealGivesSevenCardsEach() {
        GameState state = new GameState(42L);
        new DealPhase().handle(state, new PassMove());
        for (Player p : state.getPlayers()) {
            assertEquals(7, p.getHand().size());
        }
        assertEquals(3, state.getPrikup().size());
        assertNotNull(state.getTrump());
    }
}