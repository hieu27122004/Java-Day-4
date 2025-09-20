import java.util.*;

public class Main {
    public static void main(String[] args) {
        Database db = new Database();

        // Tạo bảng User
        Schema userSchema = new Schema(List.of(
                new Column("id", DataType.INTEGER, false),
                new Column("name", DataType.STRING, false),
                new Column("age", DataType.INTEGER, true)
        ));
        db.createTable("User", userSchema);
        Table userTable = db.getTable("User");

        // Thêm user với tên "Tran" và "Hieu"
        Row r1 = new Row(); r1.set("id", 1); r1.set("name", "Tran"); r1.set("age", 21);
        Row r2 = new Row(); r2.set("id", 2); r2.set("name", "Hieu"); r2.set("age", 19);
        userTable.insert(r1); userTable.insert(r2);

        // CRUD và Query
        System.out.println("Users age>20:");
        userTable.select(r -> (Integer) r.get("age") > 20).forEach(System.out::println);

        // Index
        userTable.createIndex("id");
        System.out.println("Find by index id=2: " + userTable.selectByIndex("id", 2));

        // Transaction
        userTable.begin();
        userTable.delete(r -> ((Integer) r.get("id")) == 1);
        userTable.rollback();
        System.out.println("After rollback: " + userTable.getRows());

        // Aggregation
        System.out.println("AVG age: " + Aggregation.avg(userTable.getRows(), "age"));

        // Join
        Schema postSchema = new Schema(List.of(
                new Column("pid", DataType.INTEGER, false),
                new Column("uid", DataType.INTEGER, false),
                new Column("content", DataType.STRING, false)
        ));
        db.createTable("Post", postSchema);
        Table postTable = db.getTable("Post");
        Row p1 = new Row(); p1.set("pid", 100); p1.set("uid", 1); p1.set("content", "Xin chao");
        Row p2 = new Row(); p2.set("pid", 101); p2.set("uid", 2); p2.set("content", "Hello");
        postTable.insert(p1); postTable.insert(p2);

        System.out.println("Inner Join User.id=Post.uid:");
        List<Row> joined = JoinUtils.innerJoin(userTable, postTable, "id", "uid");
        joined.forEach(System.out::println);
    }
}
