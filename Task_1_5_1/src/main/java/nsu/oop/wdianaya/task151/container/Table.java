package nsu.oop.wdianaya.task151.container;

import nsu.oop.wdianaya.task151.core.Element;
import nsu.oop.wdianaya.task151.inline.Text;
import nsu.oop.wdianaya.task151.utils.TableAlignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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

    private Table(TableBuilder tableBuilder) {
        this.rows = tableBuilder.rows;
        this.alignments = tableBuilder.alignments;
        this.rowLimit = tableBuilder.rowLimit;
        this.columnCount = tableBuilder.columnCount;
    }

    public static class TableBuilder {
        private final List<List<Element>> rows = new ArrayList<>();
        private final List<TableAlignment> alignments = new ArrayList<>();
        private int rowLimit = Integer.MAX_VALUE;
        private int columnCount = UNINITIALIZED_COLUMN_COUNT;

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

        public TableBuilder addRow(String... strings) {
            List<Element> elements = Arrays.stream(strings)
                    .map(Text::new)
                    .collect(Collectors.toList());
            return addRow(elements);
        }

        public TableBuilder withAlignments(TableAlignment... aligns) {
            this.alignments.addAll(Arrays.asList(aligns));
            return this;
        }

        public TableBuilder withRowLimit(Integer limit) {
            this.rowLimit = Math.min(rowLimit, limit);
            return this;
        }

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
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Table table = (Table) obj;
        return rowLimit == table.rowLimit &&
                columnCount == table.columnCount &&
                Objects.equals(rows, table.rows) &&
                Objects.equals(alignments, table.alignments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rows, alignments, rowLimit, columnCount);
    }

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

    private TableAlignment getAlignment(int colIndex) {
        if (colIndex < alignments.size()) {
            return alignments.get(colIndex);
        }
        return TableAlignment.ALIGN_LEFT;
    }
}