package nsu.oop.wdianaya.task151.container;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import nsu.oop.wdianaya.task151.core.Element;
import nsu.oop.wdianaya.task151.utils.ListType;

/**
 * Представляет список в формате Markdown.
 * <p>
 * Поддерживает два вида списков: маркированные (unordered) и нумерованные
 * (ordered). Тип списка задаётся через {@link ListType}.
 * <p>
 * Является контейнером и может содержать в себе
 * любые другие элементы Markdown: текст, картинки, блоки кода, вложенные
 * списки и т.д.
 */
public class MarkdownList extends Element {
    private static final int START_INDEX = 1;
    private final ListType type;
    private final List<Element> elements;

    /**
     * Приватный конструктор, используемый Билдером.
     *
     * @param markdownListBuilder билдер с накопленными данными о типе и элементах списка
     */
    private MarkdownList(MarkdownListBuilder markdownListBuilder) {
        this.type = markdownListBuilder.type;
        this.elements = markdownListBuilder.elements;
    }

    /**
     * MarkdownListBuilder.
     */
    public static class MarkdownListBuilder {
        private final ListType type;
        private final List<Element> elements = new ArrayList<>();

        /**
         * Создает билдер списка с указанным типом.
         *
         * @param type тип списка (маркированный или нумерованный)
         */
        public MarkdownListBuilder(ListType type) {
            this.type = type;
        }

        /**
         * Добавляет один элемент в список.
         * Если передан {@code null}, элемент просто игнорируется.
         *
         * @param element элемент для добавления
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public MarkdownListBuilder addElement(Element element) {
            if (element != null) {
                this.elements.add(element);
            }
            return this;
        }

        /**
         * Добавляет несколько элементов в список за один раз.
         * Если переданный список равен {@code null}, он игнорируется.
         *
         * @param newElements список элементов для добавления
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public MarkdownListBuilder addElements(List<Element> newElements) {
            if (newElements != null) {
                this.elements.addAll(newElements);
            }
            return this;
        }

        /**
         * Создает и возвращает готовый объект {@link MarkdownList}.
         *
         * @return новый экземпляр {@code MarkdownList}
         */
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
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MarkdownList that = (MarkdownList) obj;
        return type == that.type && Objects.equals(elements, that.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, elements);
    }

}
