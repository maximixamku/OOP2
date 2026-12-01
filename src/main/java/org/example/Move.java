package main.java.org.example;

public sealed interface Move
        permits BidMove, DiscardMove, MarriageMove, PassMove, PlayCardMove {
}
