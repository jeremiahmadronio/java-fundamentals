package basics;

public class SwitchExpressions {

    enum OrderStatus {
        PENDING, ORDERED, SHIPPED, COMPLETED, CANCELLED
    }

    public static void main(String[] args) {

        OrderStatus status = OrderStatus.PENDING;
        int day = 3;

        // Basic arrow syntax (no break, no fall-through)
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Other";
        };

        // Multi-label case (group values together)
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid";
        };

        // Enum exhaustive switch (no default needed if all cases are covered)
        String label = switch (status) {
            case PENDING, ORDERED -> "Awaiting stock";
            case SHIPPED -> "In transit";
            case COMPLETED -> "Done";
            case CANCELLED -> "Cancelled";
        };

        // Multi-line block using yield to return a value
        int priority = switch (status) {
            case PENDING -> {
                int base = 1;
                yield base + 2;                       // yield returns the value from the block
            }
            case ORDERED, SHIPPED -> 2;
            default -> 0;
        };

        // Pattern matching with null & when guard (Java 21+)
        Object input = "jonbrix";
        String typeInfo = switch (input) {
            case null -> "Null value";                // handle null directly inside switch
            case String s when s.isBlank() -> "Blank string";
            case String s -> "String: " + s;
            case Integer i -> "Integer: " + i;
            default -> "Unknown type";
        };
    }
}
