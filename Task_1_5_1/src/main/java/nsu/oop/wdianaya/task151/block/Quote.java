package nsu.oop.wdianaya.task151.block;

import nsu.oop.wdianaya.task151.core.Element;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Представляет цитату в формате Markdown.
 * <p>
 * Цитата выделяется символом {@code >} в начале каждой строки.
 * Поскольку цитата может содержать несколько абзацев, списков или даже
 * других цитат, этот класс является контейнером
 * и хранит в себе список других элементов.
 */
public class Quote extends Element {
    private static final String QUOTE_SYMBOL = "> ";
    private static final String NEW_STRING = "\n";
    private final List<Element> elements;

    /**
     * Приватный конструктор, используемый Билдером.
     *
     * @param quoteBuilder билдер, содержащий накопленный список элементов цитаты
     */
    private Quote(QuoteBuilder quoteBuilder) {
        this.elements = quoteBuilder.elements;
    }

    /**
     * Builder для Quote.
     */
    public static class QuoteBuilder {
        private final List<Element> elements = new ArrayList<>();

        /**
         * Добавляет один элемент в цитату.
         *
         * @param element элемент для добавления (текст, список, картинка и т.д.)
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public QuoteBuilder addElement(Element element) {
            this.elements.add(element);
            return this;
        }

        /**
         * Добавляет несколько элементов в цитату за один раз.
         *
         * @param newElements список элементов для добавления
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public QuoteBuilder addElements(List<Element> newElements) {
            if (newElements != null) {
                this.elements.addAll(newElements);
            }
            return this;
        }

        /**
         * Создает и возвращает готовый объект {@link Quote}.
         *
         * @return новый экземпляр {@code Quote}
         */
        public Quote build() {
            return new Quote(this);
        }
    }

    @Override
    public String toMarkdown() {
        if (elements.isEmpty()) {
            return "";
        }

        StringBuilder rawContent = new StringBuilder();
        for (Element el : elements) {
            rawContent.append(el.toMarkdown()).append(NEW_STRING);
        }

        String content = rawContent.toString().trim();
        String quotedContent = content.replace(NEW_STRING,
                NEW_STRING + QUOTE_SYMBOL);

        return QUOTE_SYMBOL + quotedContent;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Quote quote = (Quote) obj;
        return Objects.equals(elements, quote.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(elements);
    }
}
