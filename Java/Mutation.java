
import java.util.Arrays;
import java.util.List;

public class Mutation {

    // Reset all employee roles
    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {
            "Manager", "Developer", "Tester"
        };

        // Reset roster
        List<String> list =
            resetShiftRoster(roster, "OPEN");

        System.out.println("After reset: " + list);

        // Modify an existing element
        list.set(0, "Admin");

        System.out.println("After modification: "
                + Arrays.toString(roster));

        // Try adding a new element
        try {
            list.add("Designer");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add new elements");
        }
    }
}
