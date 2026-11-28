package nsu.oop.wdianaya.task151.inline;

import java.util.Objects;

import nsu.oop.wdianaya.task151.core.Element;
import nsu.oop.wdianaya.task151.utils.HeadingLevel;

/**
 * Представляет заголовок в формате Markdown.
 * Заголовки обозначаются символами решетки {@code #} в начале строки.
 * Количество решеток определяет уровень заголовка (от 1 до 6). Уровень задается
 * с помощью перечисления {@link HeadingLevel}.
 */
public class Heading extends Element {
    private static final String SYMBOL_FOR_HEADING = "#";
    private static final String WHITESPACE = " ";
    private final HeadingLevel level;
    private final String text;

    /**
     * Создает новый заголовок.
     *
     * @param level уровень заголовка (от {@code ONE} до {@code SIX})
     * @param text  текст заголовка
     * @throws NullPointerException если {@code level} или {@code text} равны {@code null}
     */
    public Heading(HeadingLevel level, String text) {
        this.level = Objects.requireNonNull(level,
                "Heading level cannot be null"
        );
        this.text = Objects.requireNonNull(text,
                "Heading text cannot be null"
        );
    }

    @Override
    public String toMarkdown() {
        StringBuilder headString = new StringBuilder();
        headString.append(SYMBOL_FOR_HEADING.repeat(level.getValue()));
        headString.append(WHITESPACE);
        headString.append(text);
        return headString.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Heading heading = (Heading) obj;

        return level == heading.level && Objects.equals(text, heading.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, text);
    }
}
