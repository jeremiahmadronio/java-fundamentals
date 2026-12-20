import java.util.List;

/**
 * Loops - Basic Java loops.
 * Covers while, do-while, for, and for-each.
 */
public class Loops {

    public static void main(String[] args) {
        

        // while loop: checks the condition first, then runs.
        // Counts from 0 to 10.
        int num = 0;

        while (num <= 10) {
            System.out.println("Count: " + num);
            num++; // without this, the loop never stops
        }



        // do-while loop: runs first, then checks the condition.
        // Always runs at least once. Counts from 1 to 5.
        int counter = 1;

        do {
            System.out.println(counter);
            counter++;
        } while (counter <= 5);



        // for loop: start, condition, and update are in one line.
        // Best when you already know how many times to repeat.
        for (int i = 0; i <= 5; i++) {
            System.out.println(i);
        }



        // for-each loop: goes through every item in a list or array.
        // Read it as "for each name in names".
        List<String> names = List.of("Juan", "Lucas", "Jacob", "Marcos");

        for (String name : names) {
            System.out.println(name);
        }
    }
}