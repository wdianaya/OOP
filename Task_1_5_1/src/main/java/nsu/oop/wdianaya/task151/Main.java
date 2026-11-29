package nsu.oop.wdianaya.task151;

import java.util.ArrayList;
import java.util.List;
import nsu.oop.wdianaya.task151.block.CodeBlock;
import nsu.oop.wdianaya.task151.block.Quote;
import nsu.oop.wdianaya.task151.container.MarkdownList;
import nsu.oop.wdianaya.task151.container.Table;
import nsu.oop.wdianaya.task151.core.Element;
import nsu.oop.wdianaya.task151.inline.Heading;
import nsu.oop.wdianaya.task151.inline.Image;
import nsu.oop.wdianaya.task151.inline.Task;
import nsu.oop.wdianaya.task151.inline.Text;
import nsu.oop.wdianaya.task151.utils.HeadingLevel;
import nsu.oop.wdianaya.task151.utils.ListType;
import nsu.oop.wdianaya.task151.utils.TableAlignment;

/**
 * Пример работы программы из условия.
 */
public class Main {
    /**
     * Основной метод для примера.
     */
    public static void main(String[] args) {
        printTable();
        printTaskList();
        printCode();
        printImage();
        printQuote();
    }

    /**
     * Список и задачи.
     */
    private static void printTaskList() {
        Heading head = new Heading(HeadingLevel.TWO, "TO DO лист");
        System.out.println(head.toMarkdown());

        try {
            MarkdownList toDoList = new MarkdownList.MarkdownListBuilder(ListType.ORDERED)
                    .addElement(new Task("лаба ООП", true))
                    .addElement(new Task("кр пролог", true))
                    .addElement(new Task("диффуры", false))
                    .build();
            System.out.println(toDoList.toMarkdown());
        } catch (NullPointerException e) {
            System.err.println("Ошибка переданных данных: " + e.getMessage());
        }
        System.out.println("\n");
    }

    /**
     * Таблица из примера условия.
     */
    private static void printTable() {
        try {
            Table.TableBuilder tableBuilder = new Table.TableBuilder()
                    .withAlignments(TableAlignment.ALIGN_RIGHT,
                            TableAlignment.ALIGN_LEFT)
                    .withRowLimit(8)
                    .addRow("Index", "Random");
            for (int i = 1; i <= 5; i++) {
                final var value = (int) (Math.random() * 10);
                if (value > 5) {
                    List<Element> elem = new ArrayList<>();
                    elem.add(new Text(String.valueOf(i)));
                    elem.add(new Text.Bold(String.valueOf(value)));
                    tableBuilder.addRow(elem);
                } else {
                    List<Element> elem = new ArrayList<>();
                    elem.add(new Text(String.valueOf(i)));
                    elem.add(new Text(String.valueOf((int) (Math.random() * 10))));
                    tableBuilder.addRow(elem);
                }
            }
            System.out.println(tableBuilder.build().toMarkdown());
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка валидации таблицы: " + e.getMessage());
        } catch (NullPointerException e) {
            System.err.println("Ошибка переданных данных: " + e.getMessage());
        }
        System.out.println("\n");
    }

    /**
     * блок кода.
     */
    private static void printCode() {
        Heading head = new Heading(HeadingLevel.TWO, "Пример кода");
        System.out.println(head.toMarkdown());

        try {
            CodeBlock codeBlock = new CodeBlock.CodeBlockBuilder()
                    .withLanguage("java")
                    .withCode("public class HelloWorld {\n"
                            + "    public static void main(String[] args) {\n"
                            + "        System.out.println(\"Hello, Markdown!\");\n"
                            + "    }\n" + "}")
                    .build();
            System.out.println(codeBlock.toMarkdown());
        } catch (NullPointerException e) {
            System.err.println("Ошибка переданных данных: " + e.getMessage());
        }
        System.out.println("\n");
    }

    /**
     * Изображение.
     */
    private static void printImage() {
        Heading head = new Heading(HeadingLevel.TWO, "Labuba");
        System.out.println(head.toMarkdown());
        try {
            Image image = new Image("Labuba",
                    "https://labuba.com/lol.jpg",
                    "-");
            System.out.println(image.toMarkdown());
        } catch (NullPointerException e) {
            System.err.println("Ошибка переданных данных: " + e.getMessage());
        }
        System.out.println("\n");
    }

    /**
     * Цитата.
     */
    private static void printQuote() {
        Heading head = new Heading(HeadingLevel.TWO, "Цитата");
        System.out.println(head.toMarkdown());

        try {
            Quote quote = new Quote.QuoteBuilder()
                    .addElement(new Text("Это пример цитаты."))
                    .addElement(new Text("Некст абзац."))
                    .build();
            System.out.println(quote.toMarkdown());
        } catch (NullPointerException e) {
            System.err.println("Ошибка переданных данных: " + e.getMessage());
        }
        System.out.println("\n");
    }
}