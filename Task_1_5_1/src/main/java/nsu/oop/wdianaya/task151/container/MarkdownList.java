package nsu.oop.wdianaya.task151.container;

import nsu.oop.wdianaya.task151.core.Element;
import nsu.oop.wdianaya.task151.utils.ListType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MarkdownList extends Element {
    private static final int START_INDEX = 1;
    private final ListType type;
    private final List<Element> elements;

    private MarkdownList(MarkdownListBuilder markdownListBuilder) {
        this.type = markdownListBuilder.type;
        this.elements = markdownListBuilder.elements;
    }

    public static class MarkdownListBuilder {
        private final ListType type;
        private final List<Element> elements = new ArrayList<>();

        public MarkdownListBuilder(ListType type) {
            this.type = type;
        }

        public MarkdownListBuilder addElement(Element element) {
            if (element != null) {
                this.elements.add(element);
            }
            return this;
        }

        public MarkdownListBuilder addElements(List<Element> newElements) {
            if (newElements != null) {
                this.elements.addAll(newElements);
            }
            return this;
        }

        public MarkdownList build() {
            return new MarkdownList(this);
        }
    }

    @Override
    public String toMarkdown() {
        if (elements.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        int counter = START_INDEX;

        for (Element element : elements) {
            String prefix;
            if (type == ListType.ORDERED) {
                prefix = counter++ + ". ";
            } else {
                prefix = "- ";
            }

            String elementText = element.toMarkdown();

            String indent = " ".repeat(prefix.length());
            elementText = elementText.replace("\n", "\n" + indent);

            sb.append(prefix).append(elementText).append("\n");
        }
        return sb.toString().trim();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MarkdownList that = (MarkdownList) obj;
        return type == that.type && Objects.equals(elements, that.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, elements);
    }

}
