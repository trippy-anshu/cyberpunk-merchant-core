import java.util.HashMap;
import java.util.Map;

public class Cargo {
    private double corporateCredits;
    private Map<String, Integer> inventory; // Tracks Item Name -> Quantity Owned

    public Cargo(double startingCredits) {
        this.corporateCredits = startingCredits;
        this.inventory = new HashMap<>();
    }

    public double getCredits() { return corporateCredits; }

    public void buyAsset(Item item, int quantity) {
        double cost = item.getCurrentPrice() * quantity;
        if (corporateCredits >= cost) {
            corporateCredits -= cost;
            inventory.put(item.getName(), inventory.getOrDefault(item.getName(), 0) + quantity);
            System.out.println("🚀 SECURE TRANSACTION: Bought " + quantity + "x [" + item.getName() + "] for Checksum: 🪙" + String.format("%.2f", cost));
        } else {
            System.out.println("❌ TRANSACTION TERMINATED: Insufficient Credits in Neural Wallet!");
        }
    }

    public void displayManifest() {
        System.out.println("\n--- 🛰️ STARSHIP CARGO MANIFEST ---");
        System.out.println("Wallet Balance: 🪙" + String.format("%.2f", corporateCredits));
        inventory.forEach((name, qty) -> System.out.println(" ▪ " + name + ": " + qty + " units"));
        System.out.println("---------------------------------");
    }
}
