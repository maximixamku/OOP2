package main.java.org.example.phases;

import main.java.org.example.*;

import java.util.ArrayList;
import java.util.List;

public class DealPhase implements GamePhase {

    @Override
    public List<GameEvent> handle(GameState state, Move move) {
        List<GameEvent> events = new ArrayList<>();

        Deck deck = new Deck(state.getRandom());
        state.setDeck(deck);

        // очистить руки от прошлого раунда
        for (Player p : state.getPlayers()) {
            p.clearHand();
        }
        for (Player p : state.getPlayers()) {
            p.addCards(deck.draw(7));
            events.add(new GameEvent(p.getName() + " получил 7 карт"));
        }

        List<Card> prikup = deck.draw(3);
        state.setPrikup(prikup);

        Suit trump = prikup.getLast().getSuit();
        state.setTrump(trump);
        events.add(new GameEvent("Прикуп: " + prikup + ", козырь: " + trump.getName()));

        //торговлю начинает игрок 0
        state.setCurrentPlayerIndex(0);
        state.setCurrentBid(0);
        state.setAuctionWinnerIndex(-1);
        state.setCurrentPhase(new BiddingPhase());

        events.add(new GameEvent("Начало торговли"));
        return events;
    }

    @Override
    public String getName() {
        return "Раздача";
    }
}