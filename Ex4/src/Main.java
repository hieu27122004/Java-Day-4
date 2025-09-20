import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Player p1 = new Player("Trung", 20);
        Player p2 = new Player("Hieu", 20);

        Weapon sword = new Weapon("Iron Sword", Rarity.COMMON, 3);
        Armor helmet = new Armor("Steel Helmet", Rarity.RARE, 2);
        Consumable potion = new Consumable("Healing Potion", Rarity.COMMON, 0.5);
        Material herb = new Material("Magic Herb", Rarity.COMMON, 0.1);

        // Thêm vật phẩm vào kho
        p1.getInventory().addItem(sword, 1);
        p1.getInventory().addItem(potion, 5);
        p1.getInventory().addItem(herb, 10);

        p2.getInventory().addItem(helmet, 1);

        // Hiển thị kho
        p1.getInventory().showInventory();
        p2.getInventory().showInventory();

        // Trang bị
        p1.getEquipment().equip(EquipmentSlot.WEAPON, sword);
        p2.getEquipment().equip(EquipmentSlot.HEAD, helmet);
        p1.getEquipment().showEquipment();

        // Sắp xếp/lọc
        System.out.println("Filtered (Consumable):");
        for (Item item : p1.getInventory().filterByCategory(ItemCategory.CONSUMABLE)) {
            System.out.println(item.getName());
        }
        System.out.println("Sorted by rarity:");
        for (Item item : p1.getInventory().sortByRarity()) {
            System.out.println(item.getName() + " (" + item.getRarity() + ")");
        }

        // Trao đổi
        TradeSystem.trade(p1, potion, 2, p2, helmet, 1);

        // Crafting
        Map<Item, Integer> recipe = new HashMap<>();
        recipe.put(herb, 5);
        Consumable superPotion = new Consumable("Super Potion", Rarity.RARE, 1);
        CraftingSystem.craft(p1, superPotion, recipe);

        // Hiển thị kho sau trao đổi & chế tạo
        p1.getInventory().showInventory();
        p2.getInventory().showInventory();
    }
}
