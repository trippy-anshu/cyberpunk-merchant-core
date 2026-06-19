public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("🌌 MATRIX BLACK MARKET TRADING CORE ACTIVATED 🌌");
        System.out.println("=================================================\n");

        // 1. Initialize specialized market broker
        MarketBroker nightCityNode = new MarketBroker();
        
        Item brainMod = new Item("Synthetic Brain Upgrade (AI-v4)", 500.0);
        Item plasmaBlade = new Item("Thermal Plasma Edge Core", 750.0);
        
        nightCityNode.enlistAsset(brainMod);
        nightCityNode.enlistAsset(plasmaBlade);

        // 2. Initialize Starting Ledger States
        Cargo playerStorage = new Cargo(2500.0);
        playerStorage.displayManifest();

        // --- TICK CYCLE 01 ---
        System.out.println("\n📅 [CYCLE TICK 01]");
        playerStorage.buyAsset(brainMod, 2);
        // Log transaction to database file
        TransactionLog.appendTrade("BUY", brainMod.getName(), 2, (brainMod.getCurrentPrice() * 2));

        // --- TICK CYCLE 02 (Run advanced loops) ---
        System.out.println("\n📅 [CYCLE TICK 02]");
        nightCityNode.triggerGlobalMarketShift(); // Algorithmic pricing shift execution
        
        playerStorage.buyAsset(plasmaBlade, 1);
        TransactionLog.appendTrade("BUY", plasmaBlade.getName(), 1, plasmaBlade.getCurrentPrice());

        // Display terminal manifest positions
        playerStorage.displayManifest();
    }
}
