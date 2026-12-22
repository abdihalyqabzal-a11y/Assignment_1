// A student with one bag.
public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("a student must have a name");
        }
        this.name = name;
        setBagSize(bagSize); // the size check is written only once, in the setter
    }

    public void setBagSize(int bagSize) {
        if (bagSize < 1 || bagSize > 100) {
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }
        this.bagSize = bagSize;
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }
}
