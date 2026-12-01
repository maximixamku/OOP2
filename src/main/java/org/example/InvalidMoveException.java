    package main.java.org.example;

/** Недопустимый ход: бросается фазами при нарушении правил. */
public class InvalidMoveException extends RuntimeException {

    public InvalidMoveException(String message) {
        super(message);
    }
}