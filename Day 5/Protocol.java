
import java.util.Arrays;

public class Protocol {

    // Compare two byte arrays as unsigned values
    public static int compareUnsignedHeaders(
            byte[] left, byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        // Compare 200 and 50
        int result1 = compareUnsignedHeaders(a, b);

        // Compare 200 and 127
        int result2 = compareUnsignedHeaders(a, c);

        if (result1 > 0) {
            System.out.println("200 is greater than 50");
        }

        if (result2 > 0) {
            System.out.println("200 is greater than 127");
        }

        // Unit-style assertions
        assert result1 > 0;
        assert result2 > 0;

        System.out.println("All assertions passed");
    }
}
