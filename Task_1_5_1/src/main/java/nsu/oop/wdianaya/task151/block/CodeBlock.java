package nsu.oop.wdianaya.task151.block;

import nsu.oop.wdianaya.task151.core.Element;

import java.util.Objects;

public class CodeBlock extends Element {
    private static final String BACKTICKS = "```";
    private String code;
    private String language;

    private CodeBlock(CodeBlockBuilder codeBlockBuilder) {
        this.code = Objects.requireNonNull(
                codeBlockBuilder.code,
                "Code cannot be null"
        );
        this.language = codeBlockBuilder.language;
    }

    public static class CodeBlockBuilder {
        private String code;
        private String language;

        public CodeBlockBuilder withCode(String code) {
            this.code = code;
            return this;
        }

        public CodeBlockBuilder withLanguage(String language) {
            this.language = language;
            return this;
        }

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
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CodeBlock that = (CodeBlock) obj;
        return Objects.equals(code, that.code) &&
                Objects.equals(language, that.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, language);
    }

}
