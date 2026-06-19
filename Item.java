import java.util.Random;

public class Item {
    private String name;
    private double basePrice;
    private double currentPrice;
    private Random random;

    public Item(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
        this.currentPrice = basePrice;
        this.random = new Random();
    }

    public String getName() { return name; }
    public double getCurrentPrice() { return currentPrice; }

    // Algorithm: Simulated Market Crash or Surge
    public void fluctuateMarket() {
        // Generates a price shift between -25% and +35%
        double percentShift = -0.25 + (0.35 - (-0.25)) * random.nextDouble();
        this.currentPrice = Math.max(10.0, this.currentPrice * (1.0 + percentShift));
    }
}
