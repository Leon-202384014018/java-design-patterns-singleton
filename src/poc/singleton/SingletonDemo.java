package poc.singleton;

/**
 * Proof of concept for the Singleton pattern.
 *
 * It shows two things:
 *  1. getInstance() always returns the very same object (a == b).
 *  2. A change made through one reference is visible through the other,
 *     because both point to the same single instance.
 */
public class SingletonDemo {

    public static void main(String[] args) {
        CampusSettings a = CampusSettings.getInstance();
        CampusSettings b = CampusSettings.getInstance();

        System.out.println("=== Singleton POC: CampusSettings ===");
        System.out.println("a            : " + a);
        System.out.println("b            : " + b);
        System.out.println("a == b       : " + (a == b));
        System.out.println("hash a == b  : " + (a.hashCode() == b.hashCode()));

        // Change the semester through reference a, then read it through b.
        a.setSemester("2026-2027-2");
        System.out.println("after a.setSemester(\"2026-2027-2\")");
        System.out.println("b.getSemester(): " + b.getSemester());

        if (a != b) {
            throw new AssertionError("Singleton broken: two instances exist");
        }
        System.out.println("Result: only one instance exists - singleton works.");
    }
}