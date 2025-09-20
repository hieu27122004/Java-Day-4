import java.util.Map;

public class CraftingSystem {
    // Chế tạo vật phẩm mới dựa trên vật liệu yêu cầu
    public static boolean craft(Player player, Item result, Map<Item, Integer> recipe) {
        // Kiểm tra đủ vật liệu
        for (Map.Entry<Item, Integer> e : recipe.entrySet()) {
            Item material = e.getKey();
            int qty = e.getValue();
            // check đủ số lượng
            if (!player.getInventory().removeItem(material, qty)) {
                System.out.println("Không đủ nguyên liệu: " + material.getName());
                // Trả lại các nguyên liệu đã trừ
                for (Map.Entry<Item, Integer> f : recipe.entrySet()) {
                    if (f.getKey() != material)
                        player.getInventory().addItem(f.getKey(), f.getValue());
                }
                return false;
            }
        }
        // Thêm item kết quả vào kho
        player.getInventory().addItem(result, 1);
        System.out.println("Chế tạo thành công: " + result.getName());
        return true;
    }
}
