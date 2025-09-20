public class Material extends BaseItem {
    public Material(String name, Rarity rarity, double weight) {
        super(name, ItemCategory.MATERIAL, rarity, weight);
    }

    @Override
    public boolean isStackable() {
        return true;
    }
}
