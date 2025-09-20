import java.util.*;

public class Aggregation {
    public static double sum(List<Row> rows, String col) {
        double s = 0;
        for(Row r:rows) {
            Object v = r.get(col);
            if(v instanceof Number n) s+=n.doubleValue();
        }
        return s;
    }
    public static double avg(List<Row> rows, String col) {
        return rows.isEmpty() ? 0 : sum(rows,col)/rows.size();
    }
    public static double max(List<Row> rows, String col) {
        return rows.stream().mapToDouble(r->((Number)r.get(col)).doubleValue()).max().orElse(Double.NaN);
    }
    public static double min(List<Row> rows, String col) {
        return rows.stream().mapToDouble(r->((Number)r.get(col)).doubleValue()).min().orElse(Double.NaN);
    }
    public static int count(List<Row> rows) { return rows.size(); }
}
