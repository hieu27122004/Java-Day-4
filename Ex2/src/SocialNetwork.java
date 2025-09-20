import java.util.*;

public class SocialNetwork {
    private Map<String, User> users = new HashMap<>();
    private Map<String, Set<String>> connections = new HashMap<>();
    private Map<String, List<Post>> userPosts = new HashMap<>();

    // Thêm người dùng
    public void addUser(User user) {
        users.putIfAbsent(user.getId(), user);
        connections.putIfAbsent(user.getId(), new HashSet<>());
        userPosts.putIfAbsent(user.getId(), new ArrayList<>());
    }

    // Xóa người dùng
    public void removeUser(String userId) {
        users.remove(userId);
        connections.remove(userId);
        userPosts.remove(userId);
        for (Set<String> friends : connections.values()) {
            friends.remove(userId);
        }
    }

    // Kết bạn
    public void connect(String id1, String id2) {
        if (users.containsKey(id1) && users.containsKey(id2)) {
            connections.get(id1).add(id2);
            connections.get(id2).add(id1);
        }
    }

    // Hủy kết bạn
    public void disconnect(String id1, String id2) {
        if (users.containsKey(id1) && users.containsKey(id2)) {
            connections.get(id1).remove(id2);
            connections.get(id2).remove(id1);
        }
    }

    // Đăng bài
    public void addPost(Post post) {
        if (users.containsKey(post.getUserId())) {
            userPosts.get(post.getUserId()).add(post);
        }
    }

    // Lấy news feed (bài mới nhất của bạn bè)
    public List<Post> getNewsFeed(String userId) {
        List<Post> feed = new ArrayList<>();
        if (connections.containsKey(userId)) {
            for (String friendId : connections.get(userId)) {
                feed.addAll(userPosts.getOrDefault(friendId, Collections.emptyList()));
            }
        }
        // Sắp xếp theo thời gian giảm dần
        feed.sort((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()));
        return feed;
    }

    // Tìm đường đi ngắn nhất giữa hai người (BFS)
    public List<String> findShortestPath(String startId, String endId) {
        if (!users.containsKey(startId) || !users.containsKey(endId)) return null;
        Queue<List<String>> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        queue.add(Arrays.asList(startId));
        visited.add(startId);

        while (!queue.isEmpty()) {
            List<String> path = queue.poll();
            String last = path.get(path.size() - 1);
            if (last.equals(endId)) return path;
            for (String neighbor : connections.getOrDefault(last, Collections.emptySet())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    List<String> newPath = new ArrayList<>(path);
                    newPath.add(neighbor);
                    queue.add(newPath);
                }
            }
        }
        return null;
    }

    // Gợi ý kết bạn
    public Set<String> recommendFriends(String userId) {
        Set<String> recommended = new HashSet<>();
        if (!users.containsKey(userId)) return recommended;
        Set<String> friends = connections.getOrDefault(userId, Collections.emptySet());
        for (String friend : friends) {
            for (String friendOfFriend : connections.getOrDefault(friend, Collections.emptySet())) {
                if (!friendOfFriend.equals(userId) && !friends.contains(friendOfFriend)) {
                    recommended.add(friendOfFriend);
                }
            }
        }
        return recommended;
    }

    // Tìm người ảnh hưởng (có nhiều bạn nhất)
    public List<User> findInfluencers() {
        int max = 0;
        List<User> result = new ArrayList<>();
        for (String id : users.keySet()) {
            int size = connections.getOrDefault(id, Collections.emptySet()).size();
            if (size > max) {
                max = size;
                result.clear();
                result.add(users.get(id));
            } else if (size == max && max > 0) {
                result.add(users.get(id));
            }
        }
        return result;
    }

    // Tìm nhóm/cộng đồng (Connected Components)
    public List<Set<String>> detectCommunities() {
        Set<String> visited = new HashSet<>();
        List<Set<String>> communities = new ArrayList<>();

        for (String userId : users.keySet()) {
            if (!visited.contains(userId)) {
                Set<String> group = new HashSet<>();
                Queue<String> queue = new LinkedList<>();
                queue.add(userId);
                visited.add(userId);

                while (!queue.isEmpty()) {
                    String current = queue.poll();
                    group.add(current);
                    for (String neighbor : connections.getOrDefault(current, Collections.emptySet())) {
                        if (!visited.contains(neighbor)) {
                            visited.add(neighbor);
                            queue.add(neighbor);
                        }
                    }
                }
                communities.add(group);
            }
        }
        return communities;
    }
}
