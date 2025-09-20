public interface Item {
    String getName();
    ItemCategory getCategory();
    Rarity getRarity();
    double getWeight();
    boolean isStackable();
}