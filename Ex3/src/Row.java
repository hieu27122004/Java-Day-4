import java.util.*;

public class Row {
    private final Map<String, Object> data = new LinkedHashMap<>();
    public void set(String col, Object val) { data.put(col, val); }
    public Object get(String col) { return data.get(col); }
    public Map<String,Object> getAll() { return Collections.unmodifiableMap(data); }
    public String toString() { return data.toString(); }
}
