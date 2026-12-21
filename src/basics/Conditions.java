package basics;

public class Conditions {

    enum StockState {
        IN_STOCK, LOW_STOCK, OUT_OF_STOCK
    }

    public static void main(String[] args) {

        int stock = 12;
        int reorderPoint = 5;
        String sku = "JB-101";
        StockState state = StockState.LOW_STOCK;



        // Basic if / else-if / else
        String status;
        if (stock == 0) {
            status = "OUT";                             // exact zero check
        } else if (stock <= reorderPoint) {
            status = "LOW";                               // triggers restock alert
        } else {
            status = "OK";                                // sufficient supply
        }



        // Guard clauses (fail fast, avoid deep nesting)
        if (sku == null || sku.isBlank()) {
            return;                                       // exit early on invalid input
        }




        // Logical operators & short-circuiting
        boolean needsAlert = (stock > 0) && (stock <= reorderPoint); // right side skipped if false
        boolean blocked = (stock == 0) || (state == StockState.OUT_OF_STOCK); // short-circuits on true
        boolean notBlocked = !blocked;                    // invert boolean condition


        

        // Ternary operator (use only for short, readable expressions)
        String badge = (stock > 0) ? "Available" : "Empty";



        // Null-safe comparisons (avoid NullPointerException)
        boolean isTargetSku = "JB-101".equals(sku);       // safe even if sku is null



        // Pattern matching for instanceof (Java 16+ / 17+ / 21+ LTS)
        Object payload = stock;
        if (payload instanceof Integer qty && qty > 0) {      // check + bind without manual cast
            int nextCheck = qty - 1;                          // qty is scoped to this branch
        } else if (payload instanceof String text && !text.isBlank()) {
            int length = text.length();                       // text is scoped to this branch
        }
    }
}
