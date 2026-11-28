package nsu.oop.wdianaya.task151.core;

/**
 * Родитель для всех элементов Markdown.
 */
public abstract class Element {
    /**
     * Преобразует текущий элемент в строку в формате Markdown.
     *
     * @return строка с блоком кода в формате Markdown
     */
    abstract public String toMarkdown();

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}
