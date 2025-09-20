import java.util.*;

public class Database {
    private final Map<String, Table> tables = new HashMap<>();
    public void createTable(String name, Schema schema) {
        if(tables.containsKey(name)) throw new IllegalArgumentException("Exists "+name);
        tables.put(name, new Table(name, schema));
    }
    public Table getTable(String name) {
        Table t = tables.get(name);
        if(t==null) throw new IllegalArgumentException("No table "+name);
        return t;
    }
    public Collection<Table> listTables() { return tables.values(); }
}
