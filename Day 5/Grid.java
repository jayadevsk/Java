
import java.util.Arrays;

public class Grid {

    // Check whether two sheets are equal
    public static boolean areSheetsEqual(
            Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    // Generate hash code for the sheet
    public static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {
            {"Java", 100, 95.5},
            {"Python", 200, 85.5}
        };

        Object[][] b = {
            {"Java", 100, 95.5},
            {"Python", 200, 85.5}
        };

        // Compare both sheets
        if (areSheetsEqual(a, b)) {
            System.out.println("Sheets are equal");
        } else {
            System.out.println("Sheets are not equal");
        }

        // Generate hash codes
        int digestA = sheetDigest(a);
        int digestB = sheetDigest(b);

        System.out.println("Digest A: " + digestA);
        System.out.println("Digest B: " + digestB);

        System.out.println("Digests are equal: "
                + (digestA == digestB));
    }
}
