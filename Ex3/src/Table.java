import java.util.*;
import java.util.function.Predicate;

public class Table {
    private final String name;
    private final Schema schema;
    private final List<Row> rows = new ArrayList<>();
    private final Map<String, Map<Object, List<Row>>> indices = new HashMap<>();
    private boolean inTransaction = false;
    private final List<Runnable> transactionLog = new ArrayList<>();

    public Table(String name, Schema schema) {
        this.name = name;
        this.schema = schema;
    }

    // CRUD
    public void insert(Row row) {
        schema.validate(row);
        rows.add(row);
        for(String idxCol : indices.keySet()) {
            Object key = row.get(idxCol);
            indices.get(idxCol).computeIfAbsent(key, k->new ArrayList<>()).add(row);
        }
        if(inTransaction) transactionLog.add(()->rows.remove(row));
    }

    public List<Row> select(Predicate<Row> pred) {
        List<Row> out = new ArrayList<>();
        for(Row r : rows) if(pred.test(r)) out.add(r);
        return out;
    }

    public int update(Predicate<Row> pred, String col, Object newVal) {
        int count = 0;
        for(Row r : rows)
            if(pred.test(r)) {
                Object old = r.get(col);
                r.set(col, newVal);
                if(inTransaction) {
                    Object val = old;
                    transactionLog.add(()->r.set(col, val));
                }
                count++;
            }
        return count;
    }

    public int delete(Predicate<Row> pred) {
        Iterator<Row> it = rows.iterator();
        int count = 0;
        while(it.hasNext()) {
            Row r = it.next();
            if(pred.test(r)) {
                if(inTransaction) transactionLog.add(()->rows.add(r));
                it.remove();
                count++;
            }
        }
        return count;
    }

    public void createIndex(String col) {
        Map<Object,List<Row>> idx = new HashMap<>();
        for(Row r : rows) idx.computeIfAbsent(r.get(col), k->new ArrayList<>()).add(r);
        indices.put(col, idx);
    }

    public List<Row> selectByIndex(String col, Object value) {
        if(!indices.containsKey(col)) throw new IllegalArgumentException("No index on "+col);
        return indices.get(col).getOrDefault(value, Collections.emptyList());
    }

    // Transaction
    public void begin() { inTransaction = true; transactionLog.clear(); }
    public void commit() { inTransaction = false; transactionLog.clear(); }
    public void rollback() {
        for(int i=transactionLog.size()-1; i>=0; --i) transactionLog.get(i).run();
        inTransaction = false;
        transactionLog.clear();
    }

    public String getName() { return name; }
    public Schema getSchema() { return schema; }
    public List<Row> getRows() { return Collections.unmodifiableList(rows); }
}
