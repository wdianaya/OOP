package nsu.oop.wdianaya.task151.inline;

import nsu.oop.wdianaya.task151.core.Element;

import java.util.Objects;

public class Link extends Element {
    private final String text;
    private final String url;
    private final String title;

    public Link(String text, String url) {
        this(text, url, null);
    }

    public Link(String text, String url, String title) {
        this.text = Objects.requireNonNull(text, "Link text cannot be null");
        this.url = Objects.requireNonNull(url, "URL cannot be null");
        this.title = title;
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();

        sb.append("[").append(text).append("]");
        sb.append("(").append(url);

        if (title != null && !title.isEmpty()) {
            sb.append(" \"").append(title).append("\"");
        }

        sb.append(")");

        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Link link = (Link) obj;
        return Objects.equals(text, link.text) &&
                Objects.equals(url, link.url) &&
                Objects.equals(title, link.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, url, title);
    }
}
