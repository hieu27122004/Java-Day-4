public class Armor extends BaseItem {
    public Armor(String name, Rarity rarity, double weight) {
        super(name, ItemCategory.ARMOR, rarity, weight);
    }

    @Override
    public boolean isStackable() {
        return false;
    }
}
