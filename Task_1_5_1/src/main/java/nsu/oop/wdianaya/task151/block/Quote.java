package nsu.oop.wdianaya.task151.block;

import nsu.oop.wdianaya.task151.core.Element;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Quote extends Element {
    private static final String QUOTE_SYMBOL = "> ";
    private static final String NEW_STRING = "\n";
    private final List<Element> elements;

    private Quote(QuoteBuilder quoteBuilder) {
        this.elements = quoteBuilder.elements;
    }

    public static class QuoteBuilder {
        private final List<Element> elements = new ArrayList<>();

        public QuoteBuilder addElement(Element element) {
            this.elements.add(element);
            return this;
        }

        public QuoteBuilder addElements(List<Element> newElements) {
            if (newElements != null) {
                this.elements.addAll(newElements);
            }
            return this;
        }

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
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Quote quote = (Quote) obj;
        return Objects.equals(elements, quote.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(elements);
    }
}
