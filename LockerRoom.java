// All lockers of the gym. The rules for giving lockers are here.
public class LockerRoom {
    private Locker[] lockers;
    private int count; // how many lockers are really added

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("a locker room must have at least 1 locker");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size); // index 0 holds locker 1
        count++;
    }

    // Gives the student the smallest free locker that fits (rules 2 and 3).
    public Locker put(Student student) {
        if (findByName(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isSuitableFor(student)) {
                // "<" and not "<=": with equal sizes the smaller number stays
                if (best == null || lockers[i].getSize() < best.getSize()) {
                    best = lockers[i];
                }
            }
        }

        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    // Frees the student's locker and returns it.
    public Locker take(String name) {
        Locker locker = where(name);
        locker.take();
        return locker;
    }

    // Returns the student's locker, or an error if there is none.
    public Locker where(String name) {
        Locker locker = findByName(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        return locker;
    }

    // Only for this class: returns null if the student has no locker.
    private Locker findByName(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                text += "\n";
            }
            text += lockers[i];
        }
        return text;
    }

    public String getReport() {
        String text = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            text += locker;
            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                text += ", empty " + locker.getEmptySpace() + " l";
                occupied++;
                occupiedVolume += locker.getSize();
                emptyVolume += locker.getEmptySpace();
            }
            text += "\n";
        }

        int bagVolume = occupiedVolume - emptyVolume;
        text += "Occupied lockers: " + occupied + " of " + count + "\n";
        text += "Free volume: " + freeVolume + " l\n";
        text += "Occupied volume: " + occupiedVolume + " l (bags " + bagVolume
                + " l, empty " + emptyVolume + " l)";
        return text;
    }
}
