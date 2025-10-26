/**
 * Lab 3
 * Topic: Classes in Java
 * Task: Define class SeaBoat with at least 5 fields. 
 * Create an array of objects, sort it by one field ascending and another descending,
 * and find an object identical to a given one.
 */

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * Represents a sea boat with several characteristics.
 */
class SeaBoat {
    private String name;
    private double length; // in meters
    private int crewCount;
    private int maxSpeed; // in knots
    private String type;

    public SeaBoat(String name, double length, int crewCount, int maxSpeed, String type) {
        this.name = name;
        this.length = length;
        this.crewCount = crewCount;
        this.maxSpeed = maxSpeed;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public double getLength() {
        return length;
    }

    public int getCrewCount() {
        return crewCount;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "SeaBoat{" +
                "name='" + name + '\'' +
                ", length=" + length +
                ", crewCount=" + crewCount +
                ", maxSpeed=" + maxSpeed +
                ", type='" + type + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SeaBoat)) return false;
        SeaBoat seaBoat = (SeaBoat) o;
        return Double.compare(seaBoat.length, length) == 0 &&
                crewCount == seaBoat.crewCount &&
                maxSpeed == seaBoat.maxSpeed &&
                Objects.equals(name, seaBoat.name) &&
                Objects.equals(type, seaBoat.type);
    }
}

/**
 * Main class with executable method.
 */
public class Lab3 {
    public static void main(String[] args) {
        // Create an array of SeaBoat objects
        SeaBoat[] boats = {
                new SeaBoat("Poseidon", 50.5, 20, 30, "Research"),
                new SeaBoat("Titan", 70.0, 50, 45, "Cargo"),
                new SeaBoat("Aurora", 70.0, 25, 40, "Passenger"),
                new SeaBoat("Neptune", 70.0, 35, 42, "Military"),
                new SeaBoat("Dolphin", 30.0, 10, 28, "Fishing"),
                new SeaBoat("Mariner", 30.0, 8, 35, "Fishing")
        };

        System.out.println("=== Original Array ===");
        Arrays.stream(boats).forEach(System.out::println);

        // Sort boats by length ascending (primary), then by maxSpeed descending (secondary)
        // When length values are equal, objects are sorted by maxSpeed in descending order
        Arrays.sort(boats, Comparator.comparingDouble(SeaBoat::getLength)
                                      .thenComparing(Comparator.comparingInt(SeaBoat::getMaxSpeed).reversed()));

        System.out.println("\n=== Sorted by length (ascending) and maxSpeed (descending) ===");
        Arrays.stream(boats).forEach(System.out::println);

        // Find an object identical to a given one
        SeaBoat target = new SeaBoat("Aurora", 70.0, 25, 40, "Passenger");
        boolean found = Arrays.stream(boats).anyMatch(boat -> boat.equals(target));

        System.out.println("\nSearching for: " + target);
        System.out.println("Object found: " + found);
    }
}
