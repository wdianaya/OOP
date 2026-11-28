package nsu.oop.wdianaya.task151.block;

import java.util.Objects;

import nsu.oop.wdianaya.task151.core.Element;

/**
 * Представляет блок кода в формате Markdown.
 * <p>
 * Блок кода ограничивается тремя обратными кавычками (backticks) и может
 * содержать необязательный идентификатор языка для подсветки синтаксиса.
 */
public class CodeBlock extends Element {
    private static final String BACKTICKS = "```";
    private String code;
    private String language;

    /**
     * Приватный конструктор, используемый Билдером.
     * Гарантирует, что объект не будет создан без обязательного поля {@code code}.
     *
     * @param codeBlockBuilder билдер, содержащий накопленные данные для создания блока
     * @throws NullPointerException если поле {@code code} равно {@code null}
     */
    private CodeBlock(CodeBlockBuilder codeBlockBuilder) {
        this.code = Objects.requireNonNull(
                codeBlockBuilder.code,
                "Code cannot be null"
        );
        this.language = codeBlockBuilder.language;
    }

    /**
     * Builder для CodeBlock.
     */
    public static class CodeBlockBuilder {
        private String code;
        private String language;

        /**
         * Устанавливает содержимое блока кода.
         *
         * @param code строки с кодом
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public CodeBlockBuilder withCode(String code) {
            this.code = code;
            return this;
        }

        /**
         * Устанавливает язык программирования для подсветки синтаксиса.
         *
         * @param language название языка программирования
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public CodeBlockBuilder withLanguage(String language) {
            this.language = language;
            return this;
        }

        /**
         * Создает и возвращает готовый объект {@link CodeBlock}.
         *
         * @return новый экземпляр {@code CodeBlock}
         * @throws NullPointerException если перед вызовом этого метода
         *                              не был установлен {@code code}
         */
        public CodeBlock build() {
            return new CodeBlock(this);
        }
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();

        sb.append(BACKTICKS);
        if (language != null && !language.trim().isEmpty()) {
            sb.append(language.trim());
        }
        sb.append("\n");

        sb.append(code);

        if (!code.endsWith("\n")) {
            sb.append("\n");
        }
        sb.append(BACKTICKS);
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

        CodeBlock that = (CodeBlock) obj;
        return Objects.equals(code, that.code)
                && Objects.equals(language, that.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, language);
    }

}
