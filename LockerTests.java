// Task 5. Run this class to see the test table.
public class LockerTests {
    private static int number = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        // Normal cases
        LockerRoom room = Main.createRoom("6", "10 20 20 30 50 80");
        test(room, "put Aliya 15", "Aliya -> locker 2 (20 l)");
        test(room, "put Erlan 18", "Erlan -> locker 3 (20 l)");
        test(room, "where Erlan", "Erlan: locker 3");
        test(room, "take Aliya", "Aliya took the bag from locker 2");
        test(room, "put Aliya 12", "Aliya -> locker 2 (20 l)");

        // Edge cases
        test(room, "put Dias 30", "Dias -> locker 4 (30 l)");   // exact fit
        test(room, "put Tiny 1", "Tiny -> locker 1 (10 l)");    // smallest bag
        test(room, "put Big 81", "Error: no free locker for Big");
        test(room, "put Huge 100", "Error: no free locker for Huge");

        // Wrong input
        test(room, "put Aliya 5", "Error: Aliya already has a locker");
        test(room, "put Timur 0", "Error: a bag must have 1-100 l");
        test(room, "put Timur 101", "Error: a bag must have 1-100 l");
        test(room, "put Timur abc", "Error: abc is not a whole number");
        test(room, "put Timur", "Error: use: put NAME SIZE");
        test(room, "take Bob", "Error: Bob has no locker");
        test(room, "jump", "Error: unknown command jump");

        // Creating lockers
        testRoom("3", "10 0 30", "Error: a locker size must be 1-100");
        testRoom("1", "101", "Error: a locker size must be 1-100");
        testRoom("3", "10 20", "Error: expected 3 sizes, but got 2");
        testRoom("2", "1 100", "Locker 1 (1 l): free\nLocker 2 (100 l): free");

        // Lockers that are not sorted by size: the smallest that fits is not the first
        LockerRoom mixed = Main.createRoom("4", "100 50 20 20");
        test(mixed, "put Aliya 20", "Aliya -> locker 3 (20 l)");
        test(mixed, "put Big 100", "Big -> locker 1 (100 l)");
        test(mixed, "report", "Locker 1 (100 l): Big, bag 100 l, empty 0 l\n"
                + "Locker 2 (50 l): free\n"
                + "Locker 3 (20 l): Aliya, bag 20 l, empty 0 l\n"
                + "Locker 4 (20 l): free\n"
                + "Occupied lockers: 2 of 4\n"
                + "Free volume: 70 l\n"
                + "Occupied volume: 120 l (bags 120 l, empty 0 l)");

        System.out.println("Passed " + passed + " of " + number);
    }

    // Runs one command and checks the answer.
    private static void test(LockerRoom room, String input, String expected) {
        check(input, expected, Main.execute(room, input));
    }

    // Creates a locker room and checks its status or the error.
    private static void testRoom(String countLine, String sizesLine, String expected) {
        String actual;
        try {
            actual = Main.createRoom(countLine, sizesLine).getStatus();
        } catch (IllegalArgumentException e) {
            actual = "Error: " + e.getMessage();
        }
        check(countLine + " / " + sizesLine, expected, actual);
    }

    // Compares the results and prints one row of the table.
    private static void check(String input, String expected, String actual) {
        String result = "FAIL";
        if (actual.equals(expected)) {
            result = "PASS";
            passed++;
        }
        number++;
        System.out.println(number + " | " + input + " | " + expected + " | " + actual + " | " + result);
    }
}
