package nsu.oop.wdianaya.task151.inline;

import nsu.oop.wdianaya.task151.core.Element;

import java.util.Objects;

public class Task extends Element {
    private final String text;
    private final boolean isCompleted;

    public Task(String text, boolean isCompleted) {
        this.text = Objects.requireNonNull(text);
        this.isCompleted = isCompleted;
    }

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
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Task task = (Task) obj;
        return isCompleted == task.isCompleted && Objects.equals(text, task.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, isCompleted);
    }
}
