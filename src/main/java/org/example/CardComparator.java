package main.java.org.example;

public class CardComparator {
    private final Suit trump;

    public CardComparator(Suit trump) {
        this.trump = trump;
    }

    public Suit getTrump() {
        return trump;
    }

    public int compare(Card a, Card b) {
        boolean aTrump = a.getSuit() == trump;
        boolean bTrump = b.getSuit() == trump;
        if (aTrump != bTrump) {
            return aTrump ? 1 : -1;
        }
        int aOrder = a.getRank().getOrder();
        int bOrder = b.getRank().getOrder();
        if (aOrder == bOrder) {
            return 0;
        }
        return aOrder > bOrder ? 1 : -1;
    }
}