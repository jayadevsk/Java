
import java.util.Arrays;

public class Slice {

    public static double[] extractWindow(
            double[] samples, int start, int end) {

        if (start < 0 || start > end) {
            throw new IllegalArgumentException(
                "Invalid index range");
        }

        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {

        double[] samples = {
            10.5, 20.5, 30.5, 40.5, 50.5
        };

        double[] result = extractWindow(samples, 1, 7);

        System.out.println(Arrays.toString(result));
    }
}
