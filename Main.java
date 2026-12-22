import java.util.Scanner;

// Reads commands, calls the other classes and prints the results.
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = readRoom(scanner);
        if (room == null) {
            return; // the input ended before a correct room was entered
        }
        System.out.println(room.getStatus());

        System.out.println("Commands: put NAME SIZE, take NAME, where NAME, status, report, day BARCODE, exit");
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equals("exit")) {
                break;
            }
            if (!line.isEmpty()) {
                System.out.println(execute(room, line));
            }
        }
    }

    // Asks again until the lockers are entered correctly.
    private static LockerRoom readRoom(Scanner scanner) {
        System.out.println("Enter the number of lockers, then their sizes on the next line:");
        while (scanner.hasNextLine()) {
            String countLine = scanner.nextLine();
            if (!scanner.hasNextLine()) {
                break;
            }
            String sizesLine = scanner.nextLine();
            try {
                return createRoom(countLine, sizesLine);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return null;
    }

    // Example: createRoom("3", "10 20 30")
    public static LockerRoom createRoom(String countLine, String sizesLine) {
        int number = parseNumber(countLine.trim());
        String[] sizes = sizesLine.trim().split("\\s+");
        if (sizes.length != number) {
            throw new IllegalArgumentException("expected " + number + " sizes, but got " + sizes.length);
        }
        LockerRoom room = new LockerRoom(number);
        for (int i = 0; i < sizes.length; i++) {
            room.addLocker(parseNumber(sizes[i]));
        }
        return room;
    }

    // Runs one command and returns the text to print. Every error is caught here.
    public static String execute(LockerRoom room, String line) {
        String[] words = line.trim().split("\\s+");
        try {
            switch (words[0]) {
                case "put":
                    checkLength(words, 3, "put NAME SIZE");
                    Student student = new Student(words[1], parseNumber(words[2]));
                    Locker given = room.put(student);
                    return student.getName() + " -> locker " + given.getNumber() + " (" + given.getSize() + " l)";
                case "take":
                    checkLength(words, 2, "take NAME");
                    Locker freed = room.take(words[1]);
                    return words[1] + " took the bag from locker " + freed.getNumber();
                case "where":
                    checkLength(words, 2, "where NAME");
                    return words[1] + ": locker " + room.where(words[1]).getNumber();
                case "status":
                    checkLength(words, 1, "status");
                    return room.getStatus();
                case "report":
                    checkLength(words, 1, "report");
                    return room.getReport();
                case "day":
                    checkLength(words, 2, "day BARCODE");
                    return runDay(words[1]);
                default:
                    throw new IllegalArgumentException("unknown command " + words[0]);
            }
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    // Task 4: a new day with the empty lockers from Task 1.
    private static String runDay(String barcode) {
        if (!barcode.matches("[0-9]{6}")) {
            throw new IllegalArgumentException("a barcode must have 6 digits");
        }
        LockerRoom room = createRoom("6", "10 20 20 30 50 80");
        String text = "";
        for (int i = 0; i < barcode.length(); i++) {
            int digit = barcode.charAt(i) - '0'; // the char '7' becomes the int 7
            int bagSize = (digit + 1) * 5;
            text += execute(room, "put S" + (i + 1) + " " + bagSize) + "\n";
        }
        text += execute(room, "take S2") + "\n";
        text += execute(room, "take S5") + "\n";
        text += execute(room, "put S7 40") + "\n";
        text += execute(room, "put S8 15") + "\n";
        text += execute(room, "report");
        return text;
    }

    private static void checkLength(String[] words, int expected, String format) {
        if (words.length != expected) {
            throw new IllegalArgumentException("use: " + format);
        }
    }

    private static int parseNumber(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(text + " is not a whole number");
        }
    }
}
