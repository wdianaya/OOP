package nsu.oop.wdianaya.task151.inline;

import java.util.Objects;

import nsu.oop.wdianaya.task151.core.Element;

/**
 * Представляет обычный текст в формате Markdown.
 * Также служит базовым классом для вложенных классов, реализующих
 * строчное форматирование текста (жирный, курсив, зачеркнутый, код).
 */
public class Text extends Element {
    protected final String content;

    /**
     * Создает новый текстовый элемент.
     *
     * @param content содержимое текста
     * @throws NullPointerException если {@code content} равен {@code null}
     */
    public Text(String content) {
        this.content = Objects.requireNonNull(content,
                "Text cannot be null");
    }

    /**
     * Представляет жирный текст в Markdown.
     * Оборачивает содержимое в двойные звездочки: {@code **текст**}.
     */
    public static class Bold extends Text {
        /**
         * Создает жирный текст.
         *
         * @param content содержимое текста
         */
        public Bold(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "**" + super.toMarkdown() + "**";
        }
    }

    /**
     * Представляет курсивный текст в Markdown.
     * Оборачивает содержимое в одинарные звездочки: {@code *текст*}.
     */
    public static class Italic extends Text {
        /**
         * Создает курсивный текст.
         *
         * @param content содержимое текста
         */
        public Italic(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "*" + super.toMarkdown() + "*";
        }
    }

    /**
     * Представляет зачеркнутый текст в Markdown.
     * Оборачивает содержимое в двойные тильды: {@code ~~текст~~}.
     */
    public static class Strikethrough extends Text {
        /**
         * Создает зачеркнутый текст.
         *
         * @param content содержимое текста
         */
        public Strikethrough(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "~~" + super.toMarkdown() + "~~";
        }
    }

    /**
     * Представляет однострочный код в Markdown.
     * Оборачивает содержимое в обратные кавычки: {@code `код`}.
     */
    public static class Code extends Text {
        /**
         * Создает однострочный код.
         *
         * @param content содержимое кода
         */
        public Code(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "`" + super.toMarkdown() + "`";
        }
    }

    @Override
    public String toMarkdown() {
        return content;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Text text = (Text) obj;
        return Objects.equals(content, text.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}
