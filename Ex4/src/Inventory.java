import java.util.*;

public class Inventory {
    private final Map<String, Integer> stackableItems = new HashMap<>();
    private final List<Item> uniqueItems = new ArrayList<>();
    private final double maxWeight;
    private double currentWeight = 0;

    public Inventory(double maxWeight) {
        this.maxWeight = maxWeight;
    }

    public boolean addItem(Item item, int quantity) {
        double totalWeight = item.getWeight() * quantity;
        if (currentWeight + totalWeight > maxWeight) {
            System.out.println("Cannot add. Exceeds weight limit!");
            return false;
        }

        if (item.isStackable()) {
            stackableItems.put(item.getName(),
                    stackableItems.getOrDefault(item.getName(), 0) + quantity);
        } else {
            for (int i = 0; i < quantity; i++) {
                uniqueItems.add(item);
            }
        }
        currentWeight += totalWeight;
        return true;
    }

    public boolean removeItem(Item item, int quantity) {
        if (item.isStackable()) {
            int current = stackableItems.getOrDefault(item.getName(), 0);
            if (current < quantity) return false;
            stackableItems.put(item.getName(), current - quantity);
            if (stackableItems.get(item.getName()) == 0) stackableItems.remove(item.getName());
        } else {
            int removed = 0;
            Iterator<Item> it = uniqueItems.iterator();
            while (it.hasNext() && removed < quantity) {
                Item next = it.next();
                if (next.getName().equals(item.getName())) {
                    it.remove();
                    removed++;
                }
            }
            if (removed < quantity) return false;
        }
        currentWeight -= item.getWeight() * quantity;
        return true;
    }

    public void showInventory() {
        System.out.println("--- Inventory ---");
        for (Map.Entry<String, Integer> entry : stackableItems.entrySet()) {
            System.out.printf("%s x%d\n", entry.getKey(), entry.getValue());
        }
        for (Item item : uniqueItems) {
            System.out.println(item.getName());
        }
        System.out.println(String.format("Weight: %.2f/%.2f", currentWeight, maxWeight));
    }

    public List<Item> getAllItems() {
        List<Item> all = new ArrayList<>(uniqueItems);
        for (String name : stackableItems.keySet()) {
            int count = stackableItems.get(name);
            for (int i = 0; i < count; i++) {
                // For display/filtering purpose only, just create a dummy Material
                all.add(new Material(name, Rarity.COMMON, 0));
            }
        }
        return all;
    }

    // Sorting & filtering
    public List<Item> filterByCategory(ItemCategory category) {
        List<Item> result = new ArrayList<>();
        for (Item item : getAllItems()) {
            if (item.getCategory() == category) result.add(item);
        }
        return result;
    }

    public List<Item> sortByRarity() {
        List<Item> items = getAllItems();
        items.sort(Comparator.comparing(Item::getRarity));
        return items;
    }
}
