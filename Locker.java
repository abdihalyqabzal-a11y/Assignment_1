// One locker. If owner is null, the locker is free.
public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be 1 or more");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        // owner stays null, so a new locker is free
    }

    public boolean isFree() {
        return owner == null;
    }

    // Can this locker take this student's bag right now?
    public boolean isSuitableFor(Student student) {
        return isFree() && student.getBagSize() <= size;
    }

    public void put(Student student) {
        if (!isSuitableFor(student)) {
            throw new IllegalArgumentException("locker " + number + " is not suitable for " + student.getName());
        }
        owner = student;
    }

    public void take() {
        if (isFree()) {
            throw new IllegalArgumentException("locker " + number + " is already free");
        }
        owner = null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    // Java calls this method when a Locker is printed or joined to a String.
    @Override
    public String toString() {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return text + "free";
        }
        return text + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }
}
