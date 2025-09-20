public class Player {
    private String name;
    private Inventory inventory;
    private Equipment equipment;

    public Player(String name, double maxWeight) {
        this.name = name;
        this.inventory = new Inventory(maxWeight);
        this.equipment = new Equipment();
    }

    public Inventory getInventory() { return inventory; }
    public Equipment getEquipment() { return equipment; }
    public String getName() { return name; }
}
