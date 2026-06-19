import java.util.ArrayList;
import java.util.List;

public class MarketBroker {
    private List<Item> activeMarket;

    public MarketBroker() {
        this.activeMarket = new ArrayList<>();
    }

    public void enlistAsset(Item item) {
        activeMarket.add(item);
    }

    public List<Item> getMarketCatalog() {
        return activeMarket;
    }

    // Advanced Data Manipulation loop
    public void triggerGlobalMarketShift() {
        System.out.println("\n📡 [ALERT] RE-ROUTING MATRIX MARKET ENGINES...");
        for (Item item : activeMarket) {
            double oldPrice = item.getCurrentPrice();
            item.fluctuateMarket();
            double newPrice = item.getCurrentPrice();
            
            // Format tracking shifts for visual presentation
            String status = (newPrice >= oldPrice) ? "📈 SURGE" : "📉 CRASH";
            System.out.printf("  » %s: %s | Credits: 🪙%.2f\n", item.getName(), status, newPrice);
        }
        System.out.println("=================================================");
    }
}
