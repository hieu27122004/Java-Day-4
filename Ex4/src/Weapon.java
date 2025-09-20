public class Weapon extends BaseItem {
    public Weapon(String name, Rarity rarity, double weight) {
        super(name, ItemCategory.WEAPON, rarity, weight);
    }

    @Override
    public boolean isStackable() {
        return false;
    }
}
