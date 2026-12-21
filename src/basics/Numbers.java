package basics;

public class Numbers {

    public static void main(String[] args) {

        int qty = 12;
        int reorderPoint = 5;
        int[] stockLevels = {10, 0, 25, 4};

        // Basic arithmetic & integer division traps
        int sum = qty + reorderPoint;                 // add values -> 17
        int diff = qty - reorderPoint;                // subtract values -> 7
        int prod = qty * reorderPoint;                // multiply values -> 60
        int intDiv = 5 / 2;                           // integer division, drops decimal -> 2
        double exactDiv = 5.0 / 2;                    // floating-point division -> 2.5
        int mod = 17 % 5;                             // remainder after division -> 2

        // Increment / decrement
        int a = 5;
        int post = a++;                               // use 5 first, then increment a to 6
        int pre = ++a;                                // increment a to 7 first, then use 7

        // Bounds & overflow risk
        int min = Integer.MIN_VALUE;                  // smallest int -> -2147483648
        int max = Integer.MAX_VALUE;                  // largest int -> 2147483647
        int overflowed = max + 1;                     // wraps around silently -> -2147483648
        long safeSum = (long) max + 1;                // cast to long first to avoid wrap -> 2147483648L
        int clamped = Math.addExact(max, 0);          // throws ArithmeticException on overflow

        // Math utilities
        int absVal = Math.abs(-15);                   // positive magnitude -> 15
        int higher = Math.max(qty, reorderPoint);     // larger of two ints -> 12
        int lower = Math.min(qty, reorderPoint);      // smaller of two ints -> 5
        int floorDiv = Math.floorDiv(-5, 2);          // rounds toward -infinity -> -3

        // Comparing & boxing
        int cmp = Integer.compare(10, 20);            // compare primitives (<0, 0, >0) -> -1
        Integer boxedA = 127;                         // autoboxed; -128..127 uses IntegerCache
        Integer boxedB = 127;
        boolean cacheHit = boxedA == boxedB;          // same cached reference -> true
        Integer bigA = 200;
        Integer bigB = 200;
        boolean refTrap = bigA == bigB;               // different objects, use .equals() -> false
        boolean valEqual = bigA.equals(bigB);         // value comparison -> true

        // Parsing & formatting (String <-> int)
        int parsed = Integer.parseInt("42");          // String to primitive int (throws if invalid)
        Integer boxedParsed = Integer.valueOf("42");  // String to boxed Integer
        String fromInt = Integer.toString(qty);       // int to String -> "12"
        String hex = Integer.toHexString(255);        // base-16 String -> "ff"

        // Bitwise basics (helpful for flags / masks)
        int flags = 0b0101;                           // binary literal -> 5
        int hasBit = flags & 0b0100;                  // bitwise AND mask check -> 4 (truthy mask)
        int setBit = flags | 0b0010;                  // bitwise OR set bit -> 7
    }
}
