package nsu.oop.wdianaya.task151.inline;

import nsu.oop.wdianaya.task151.core.Element;

import java.util.Objects;

/**
 * Представляет ссылку в формате Markdown.
 * <p>
 * Синтаксис Markdown для ссылки: {@code [текст](url "заголовок")}.
 */
public class Link extends Element {
    private final String text;
    private final String url;
    private final String title;

    /**
     * Создает ссылку без заголовка (title).
     *
     * @param text отображаемый текст ссылки
     * @param url  адрес, на который ведет ссылка
     */
    public Link(String text, String url) {
        this(text, url, null);
    }

    /**
     * Создает ссылку с необязательным заголовком.
     *
     * @param text  отображаемый текст ссылки
     * @param url   адрес, на который ведет ссылка
     * @param title всплывающая подсказка (может быть {@code null})
     * @throws NullPointerException если {@code text} или {@code url} равны {@code null}
     */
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
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Link link = (Link) obj;
        return Objects.equals(text, link.text)
                && Objects.equals(url, link.url)
                && Objects.equals(title, link.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, url, title);
    }
}
