
import java.util.Arrays;

public class Prefix {

    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        double[] balances = factors.clone();

        // Calculate cumulative product
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        // Multiply by initial capital
        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        // Validate finite values
        boolean valid = Arrays.stream(balances)
                              .allMatch(Double::isFinite);

        if (!valid) {
            throw new ArithmeticException("Invalid balance");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result =
            computeDailyBalances(initialCapital, factors);

        System.out.println(Arrays.toString(result));
    }
}
