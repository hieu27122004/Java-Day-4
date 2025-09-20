public abstract class BaseItem implements Item {
    protected String name;
    protected ItemCategory category;
    protected Rarity rarity;
    protected double weight;

    public BaseItem(String name, ItemCategory category, Rarity rarity, double weight) {
        this.name = name;
        this.category = category;
        this.rarity = rarity;
        this.weight = weight;
    }

    @Override
    public String getName() { return name; }

    @Override
    public ItemCategory getCategory() { return category; }

    @Override
    public Rarity getRarity() { return rarity; }

    @Override
    public double getWeight() { return weight; }
}
