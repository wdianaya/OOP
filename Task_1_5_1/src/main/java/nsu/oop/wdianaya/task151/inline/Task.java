package nsu.oop.wdianaya.task151.inline;

import nsu.oop.wdianaya.task151.core.Element;

import java.util.Objects;

/**
 * Представляет задачу (чекбокс) в формате Markdown.
 * <p>
 * Используется внутри списков (например, {@code MarkdownList}) для создания
 * списков задач (To-Do). Синтаксис: {@code [x] Текст} для выполненной
 * задачи и {@code [ ] Текст} для невыполненной.
 * Для корректного отображения в Markdown этот элемент
 * должен находиться внутри списка (маркер {@code -} или {@code 1.} добавляет
 * сам контейнер списка).
 */
public class Task extends Element {
    private final String text;
    private final boolean isCompleted;

    /**
     * Создает задачу с указанным статусом выполнения.
     *
     * @param text        текст задачи
     * @param isCompleted {@code true}, если задача выполнена; {@code false} в противном случае
     * @throws NullPointerException если {@code text} равен {@code null}
     */
    public Task(String text, boolean isCompleted) {
        this.text = Objects.requireNonNull(text);
        this.isCompleted = isCompleted;
    }

    /**
     * Создает невыполненную задачу (по умолчанию).
     *
     * @param text текст задачи
     */
    public Task(String text) {
        this(text, false);
    }

    @Override
    public String toMarkdown() {
        String checkbox = isCompleted ? "[x]" : "[ ]";
        return checkbox + " " + text;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Task task = (Task) obj;
        return isCompleted == task.isCompleted && Objects.equals(text, task.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, isCompleted);
    }
}
