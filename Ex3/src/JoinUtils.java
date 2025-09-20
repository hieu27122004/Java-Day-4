import java.util.*;

public class JoinUtils {
    public static List<Row> innerJoin(Table t1, Table t2, String col1, String col2) {
        List<Row> result = new ArrayList<>();
        for(Row r1 : t1.getRows()) {
            Object v = r1.get(col1);
            for(Row r2 : t2.getRows()) {
                if(Objects.equals(v, r2.get(col2))) {
                    Row joined = new Row();
                    r1.getAll().forEach(joined::set);
                    r2.getAll().forEach((k,v2)->joined.set(t2.getName()+"."+k, v2));
                    result.add(joined);
                }
            }
        }
        return result;
    }
}
