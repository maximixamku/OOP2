package main.java.org.example;

/**
 * Достоинство карты. Перечисление с полями: короткое имя, номинал, очки, порядок в игре.
 * <p>
 * Важно: порядок в игре (9 &lt; J &lt; Q &lt; K &lt; 10 &lt; A) НЕ совпадает
 * с числовым номиналом, поэтому храним отдельное поле {@code order}.
 */
public enum Rank {
    NINE("9", 0, 0),
    JACK("J", 2, 1),
    QUEEN("Q",  3, 2),
    KING("K",  4, 3),
    TEN("10",  10, 4),
    ACE("A",  11, 5);

    private final String name;
    private final int points;
    private final int order;

    Rank(String name, int points, int order) {
        this.name = name;
        this.points = points;
        this.order = order;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public int getOrder() {
        return order;
    }
}