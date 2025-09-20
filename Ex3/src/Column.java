public class Column {
    private final String name;
    private final DataType type;
    private final boolean nullable;

    public Column(String name, DataType type, boolean nullable) {
        this.name = name;
        this.type = type;
        this.nullable = nullable;
    }
    public String getName() { return name; }
    public DataType getType() { return type; }
    public boolean isNullable() { return nullable; }
}
