package nsu.oop.wdianaya.task151.utils;

/**
 * Уровни заголовков.
 */
public enum HeadingLevel {
    ONE(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6);

    private final int value;

    HeadingLevel(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}