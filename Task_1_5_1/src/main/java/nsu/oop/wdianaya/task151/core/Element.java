package nsu.oop.wdianaya.task151.core;

public abstract class Element {
    abstract public String toMarkdown();

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}
