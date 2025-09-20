import java.util.Set;

public class Main {
    public static void main(String[] args) {
        SocialNetwork sn = new SocialNetwork();

        // Thêm người dùng với tên mới
        sn.addUser(new User("u1", "Tran"));
        sn.addUser(new User("u2", "Trung"));
        sn.addUser(new User("u3", "Hieu"));
        sn.addUser(new User("u4", "Khoi"));
        sn.addUser(new User("u5", "Son"));

        // Kết bạn
        sn.connect("u1", "u2");
        sn.connect("u1", "u3");
        sn.connect("u2", "u4");
        sn.connect("u3", "u4");
        sn.connect("u4", "u5");

        // Đăng bài
        sn.addPost(new Post("p1", "u2", "Hello from Trung!"));
        sn.addPost(new Post("p2", "u3", "Chào mọi người!"));
        sn.addPost(new Post("p3", "u4", "Hôm nay trời đẹp quá!"));
        sn.addPost(new Post("p4", "u5", "Ai đi chơi không?"));

        // Xem news feed của u1
        System.out.println("News Feed của u1:");
        for (Post post : sn.getNewsFeed("u1")) {
            System.out.println(post);
        }

        // Tìm đường đi ngắn nhất từ u1 đến u5
        System.out.println("\nĐường đi ngắn nhất từ u1 đến u5:");
        System.out.println(sn.findShortestPath("u1", "u5"));

        // Gợi ý kết bạn cho u1
        System.out.println("\nGợi ý kết bạn cho u1:");
        System.out.println(sn.recommendFriends("u1"));

        // Người ảnh hưởng nhất
        System.out.println("\nInfluencers:");
        for (User u : sn.findInfluencers()) {
            System.out.println(u);
        }

        // Các cộng đồng
        System.out.println("\nCommunities:");
        for (Set<String> group : sn.detectCommunities()) {
            System.out.println(group);
        }
    }
}
