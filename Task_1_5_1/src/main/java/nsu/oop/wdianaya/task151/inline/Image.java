package nsu.oop.wdianaya.task151.inline;

import java.util.Objects;

import nsu.oop.wdianaya.task151.core.Element;

/**
 * Представляет изображение в формате Markdown.
 * <p>
 * Синтаксис Markdown для изображения: {@code ![alt-текст](url "заголовок")}.
 * Начинается с восклицательного знака {@code !}, за которым следует
 * альтернативный текст, URL и необязательный заголовок.
 */
public class Image extends Element {
    private final String altText;
    private final String url;
    private final String title;

    /**
     * Создает изображение без заголовка (title).
     *
     * @param altText альтернативный текст, отображаемый, если картинка не загрузилась
     * @param url     ссылка на изображение
     */
    public Image(String altText, String url) {
        this(altText, url, null);
    }

    /**
     * Создает изображение с необязательным заголовком.
     *
     * @param altText альтернативный текст
     * @param url     ссылка на изображение
     * @param title   всплывающая подсказка (может быть {@code null})
     * @throws NullPointerException если {@code altText} или {@code url} равны {@code null}
     */
    public Image(String altText, String url, String title) {
        this.altText = Objects.requireNonNull(altText, "Alt text cannot be null");
        this.url = Objects.requireNonNull(url, "URL cannot be null");
        this.title = title;
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();

        sb.append("![").append(altText).append("]");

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
        Image image = (Image) obj;
        return Objects.equals(altText, image.altText)
                && Objects.equals(url, image.url)
                && Objects.equals(title, image.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(altText, url, title);
    }
}
