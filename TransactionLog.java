import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TransactionLog {
    private static final String LOG_FILE = "cyber_ledger.json";

    public static void appendTrade(String action, String item, int qty, double total) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {
            
            // Format data entries securely 
            String jsonFormat = String.format(
                "{\"action\": \"%s\", \"commodity\": \"%s\", \"quantity\": %d, \"cost\": %.2f},", 
                action, item, qty, total
            );
            pw.println(jsonFormat);
            
        } catch (IOException e) {
            System.out.println("CRITICAL: Ledger write-lock failed: " + e.getMessage());
        }
    }
}
