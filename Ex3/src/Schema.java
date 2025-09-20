import java.util.*;

public class Schema {
    private final List<Column> columns;
    private final Map<String,Column> colMap = new HashMap<>();
    public Schema(List<Column> columns) {
        this.columns = columns;
        for(Column c : columns) colMap.put(c.getName(), c);
    }
    public List<Column> getColumns() { return columns; }
    public Column getColumn(String name) { return colMap.get(name); }
    public void validate(Row row) {
        for(Column c : columns) {
            Object v = row.get(c.getName());
            if(v == null && !c.isNullable())
                throw new IllegalArgumentException("NULL for NOT NULL column " + c.getName());
        }
    }
}
