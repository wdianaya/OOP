package nsu.oop.wdianaya.task151.container;

import nsu.oop.wdianaya.task151.core.Element;
import nsu.oop.wdianaya.task151.inline.Text;
import nsu.oop.wdianaya.task151.utils.TableAlignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Представляет таблицу в формате Markdown.
 * <p>
 * Таблица состоит из строк, каждая из которых содержит список элементов (ячеек).
 * Количество колонок определяется автоматически по первой добавленной строке.
 * Поддерживает настройку выравнивания для каждой колонки и ограничение
 * количества выводимых строк.
 */
public class Table extends Element {
    private static final int UNINITIALIZED_COLUMN_COUNT = -1;
    private static final int MIN_COLUMN_WIDTH = 3;
    private static final int CENTER_ALIGNMENT_DIVIDER = 2;

    private static final String SPACE = " ";
    private static final String DASH = "-";
    private static final String COLON = ":";
    private static final String PIPE = "|";
    private static final String NEWLINE = "\n";

    private final List<List<Element>> rows;
    private final List<TableAlignment> alignments;
    private final int rowLimit;
    private final int columnCount;

    /**
     * Приватный конструктор, используемый Билдером.
     *
     * @param tableBuilder билдер, содержащий накопленные данные о таблице
     */
    private Table(TableBuilder tableBuilder) {
        this.rows = tableBuilder.rows;
        this.alignments = tableBuilder.alignments;
        this.rowLimit = tableBuilder.rowLimit;
        this.columnCount = tableBuilder.columnCount;
    }

    /**
     * Table Builder.
     */
    public static class TableBuilder {
        private final List<List<Element>> rows = new ArrayList<>();
        private final List<TableAlignment> alignments = new ArrayList<>();
        private int rowLimit = Integer.MAX_VALUE;
        private int columnCount = UNINITIALIZED_COLUMN_COUNT;

        /**
         * Добавляет строку в таблицу.
         * <p>
         * Если это первая добавляемая строка, она задаёт количество колонок
         * для всей таблицы. Все последующие строки обязаны иметь такое же
         * количество ячеек.
         *
         * @param elements список элементов (ячеек) в строке
         * @return текущий экземпляр билдера для цепочки вызовов
         * @throws IllegalArgumentException если количество элементов в строке
         *                                  не совпадает с количеством колонок таблицы
         */
        public TableBuilder addRow(List<Element> elements) {
            if (columnCount == UNINITIALIZED_COLUMN_COUNT) {
                columnCount = elements.size();
            } else if (elements.size() != columnCount) {
                throw new IllegalArgumentException(
                        "Row must have " + columnCount
                                + " columns, not " + elements.size()
                );
            }
            rows.add(new ArrayList<>(elements));
            return this;
        }

        /**
         * Добавляет строку в таблицу, состоящую из простых строк.
         * Каждая переданная строка автоматически оборачивается в {@link Text}.
         *
         * @param strings переменное число строк для ячеек
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public TableBuilder addRow(String... strings) {
            List<Element> elements = Arrays.stream(strings)
                    .map(Text::new)
                    .collect(Collectors.toList());
            return addRow(elements);
        }

        /**
         * Устанавливает выравнивание для колонок таблицы.
         * Порядок переданных значений соответствует порядку колонок.
         * Если выравниваний меньше, чем колонок, оставшиеся колонки
         * будут выровнены по левому краю по умолчанию.
         *
         * @param aligns переменное число констант выравнивания
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public TableBuilder withAlignments(TableAlignment... aligns) {
            this.alignments.addAll(Arrays.asList(aligns));
            return this;
        }

        /**
         * Устанавливает максимальное количество строк, которое будет
         * выведено в итоговом Markdown представлении.
         *
         * @param limit максимальное количество строк (включая заголовок)
         * @return текущий экземпляр билдера для цепочки вызовов
         */
        public TableBuilder withRowLimit(Integer limit) {
            this.rowLimit = Math.min(rowLimit, limit);
            return this;
        }

        /**
         * Создает и возвращает готовый объект {@link Table}.
         *
         * @return новый экземпляр {@code Table}
         */
        public Table build() {
            return new Table(this);
        }
    }

    @Override
    public String toMarkdown() {
        if (rows.isEmpty()) {
            return "";
        }
        int limit = Math.min(rows.size(), rowLimit);
        List<List<Element>> limitedRows = rows.subList(0, limit);

        List<Integer> colWidths = getMaxWidth(limitedRows);

        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < limitedRows.size(); r++) {
            List<Element> row = limitedRows.get(r);
            sb.append(PIPE);

            for (int c = 0; c < columnCount; c++) {
                String cellText = row.get(c).toMarkdown();
                TableAlignment align = getAlignment(c);
                String paddedCell = padding(cellText, colWidths.get(c), align);
                sb.append(SPACE).append(paddedCell).append(SPACE).append(PIPE);
            }
            sb.append(NEWLINE);

            if (r == 0) {
                sb.append(PIPE);
                for (int c = 0; c < columnCount; c++) {
                    TableAlignment align = getAlignment(c);
                    sb.append(SPACE).append(
                            createSeparator(colWidths.get(c), align)).append(SPACE).append(PIPE);
                }
                sb.append(NEWLINE);
            }
        }
        return sb.toString().trim();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Table table = (Table) obj;
        return rowLimit == table.rowLimit
                && columnCount == table.columnCount
                && Objects.equals(rows, table.rows)
                && Objects.equals(alignments, table.alignments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rows, alignments, rowLimit, columnCount);
    }

    /**
     * Вычисляет максимальную ширину для каждой колонки.
     * Ширина колонки — это длина самой длинной строки среди всех ячеек
     * в этой колонке. Минимальная ширина ограничена константой
     * {@link #MIN_COLUMN_WIDTH}.
     *
     * @param limitedRows список строк, которые попадут в итоговую таблицу
     * @return список максимальных ширин для каждой колонки
     */
    private List<Integer> getMaxWidth(List<List<Element>> limitedRows) {
        List<Integer> colWidths = new ArrayList<>();

        for (int i = 0; i < columnCount; i++) {
            colWidths.add(MIN_COLUMN_WIDTH);
        }

        for (List<Element> row : limitedRows) {
            for (int i = 0; i < row.size(); i++) {
                int len = row.get(i).toMarkdown().length();
                if (len > colWidths.get(i)) {
                    colWidths.set(i, len);
                }
            }
        }
        return colWidths;
    }

    /**
     * Создает строку-разделитель для колонки с учетом выравнивания.
     *
     * @param width ширина колонки
     * @param align тип выравнивания
     * @return строка-разделитель
     */
    private String createSeparator(int width, TableAlignment align) {
        switch (align) {
            case ALIGN_RIGHT:
                return DASH.repeat(width - 1) + COLON;
            case ALIGN_CENTER:
                int dashesCount = Math.max(1, width - CENTER_ALIGNMENT_DIVIDER);
                return COLON + DASH.repeat(dashesCount) + COLON;
            case ALIGN_LEFT:
            default:
                return COLON + DASH.repeat(width - 1);
        }
    }

    /**
     * Дополняет текст пробелами до нужной ширины с учетом выравнивания.
     *
     * @param text  текст ячейки
     * @param width целевая ширина колонки
     * @param align тип выравнивания
     * @return текст, дополненный пробелами
     */
    private String padding(String text, int width, TableAlignment align) {
        int spacesNeeded = width - text.length();
        if (spacesNeeded <= 0) return text;

        switch (align) {
            case ALIGN_RIGHT:
                return SPACE.repeat(spacesNeeded) + text;
            case ALIGN_CENTER:
                int left = spacesNeeded / CENTER_ALIGNMENT_DIVIDER;
                int right = spacesNeeded - left;
                return SPACE.repeat(left) + text + SPACE.repeat(right);
            case ALIGN_LEFT:
            default:
                return text + SPACE.repeat(spacesNeeded);
        }
    }

    /**
     * Возвращает выравнивание для указанной колонки.
     * Если для колонки не задано конкретное выравнивание,
     * возвращает {@link TableAlignment#ALIGN_LEFT} по умолчанию.
     *
     * @param colIndex индекс колонки (начиная с 0)
     * @return выравнивание для колонки
     */
    private TableAlignment getAlignment(int colIndex) {
        if (colIndex < alignments.size()) {
            return alignments.get(colIndex);
        }
        return TableAlignment.ALIGN_LEFT;
    }
}