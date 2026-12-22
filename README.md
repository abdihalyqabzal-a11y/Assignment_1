# Gym lockers

A Java console program that gives each student the smallest free locker that fits the bag.

## Run

```
javac -d out src/*.java
java -cp out Main
java -cp out LockerTests
```

First enter the number of lockers and their sizes, for example `6` and then `10 20 20 30 50 80`.
Commands: `put NAME SIZE`, `take NAME`, `where NAME`, `status`, `report`, `day BARCODE`, `exit`.

## Class diagram

```mermaid
classDiagram
    LockerRoom "1" *-- "0..*" Locker : holds
    Locker "0..1" o-- "0..1" Student : owner
    Main ..> LockerRoom : uses
    Main ..> Student : creates
    LockerTests ..> Main : tests
    LockerTests ..> LockerRoom : uses
    Main ..> Locker : uses
    class Student {
        -name: String
        -bagSize: int
        +Student(name: String, bagSize: int)
        +setBagSize(bagSize: int) void
        +getName() String
        +getBagSize() int
    }
    class Locker {
        -number: int
        -size: int
        -owner: Student
        +Locker(number: int, size: int)
        +isFree() boolean
        +isSuitableFor(student: Student) boolean
        +put(student: Student) void
        +take() void
        +getEmptySpace() int
        +getNumber() int
        +getSize() int
        +getOwner() Student
        +toString() String
    }
    class LockerRoom {
        -lockers: Locker[]
        -count: int
        +LockerRoom(capacity: int)
        +addLocker(size: int) void
        +put(student: Student) Locker
        +take(name: String) Locker
        +where(name: String) Locker
        -findByName(name: String) Locker
        +getStatus() String
        +getReport() String
    }
    class Main {
        +main(args: String[]) void$
        -readRoom(scanner: Scanner) LockerRoom$
        +createRoom(countLine: String, sizesLine: String) LockerRoom$
        +execute(room: LockerRoom, line: String) String$
        -runDay(barcode: String) String$
        -checkLength(words: String[], expected: int, format: String) void$
        -parseNumber(text: String) int$
    }
    class LockerTests {
        -number: int$
        -passed: int$
        +main(args: String[]) void$
        -test(room: LockerRoom, input: String, expected: String) void$
        -testRoom(countLine: String, sizesLine: String, expected: String) void$
        -check(input: String, expected: String, actual: String) void$
    }
```
