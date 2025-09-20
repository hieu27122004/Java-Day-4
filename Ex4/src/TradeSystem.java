public class TradeSystem {
    // Trao đổi giữa hai người chơi
    public static boolean trade(Player p1, Item item1, int q1, Player p2, Item item2, int q2) {
        boolean r1 = p1.getInventory().removeItem(item1, q1);
        boolean r2 = p2.getInventory().removeItem(item2, q2);
        if (r1 && r2) {
            p1.getInventory().addItem(item2, q2);
            p2.getInventory().addItem(item1, q1);
            System.out.println("Trade successful!");
            return true;
        } else {
            System.out.println("Trade failed!");
            if (r1) p1.getInventory().addItem(item1, q1);
            if (r2) p2.getInventory().addItem(item2, q2);
            return false;
        }
    }
}
