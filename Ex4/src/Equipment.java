import java.util.HashMap;
import java.util.Map;

public class Equipment {
    private final Map<EquipmentSlot, Item> slots = new HashMap<>();

    public void equip(EquipmentSlot slot, Item item) {
        slots.put(slot, item);
    }

    public Item unequip(EquipmentSlot slot) {
        return slots.remove(slot);
    }

    public Item getEquipped(EquipmentSlot slot) {
        return slots.get(slot);
    }

    public void showEquipment() {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            Item item = slots.get(slot);
            System.out.println(slot + ": " + (item != null ? item.getName() : "Empty"));
        }
    }
}
