public class Consumable extends BaseItem {
    public Consumable(String name, Rarity rarity, double weight) {
        super(name, ItemCategory.CONSUMABLE, rarity, weight);
    }

    @Override
    public boolean isStackable() {
        return true;
    }
}
