import java.util.Arrays;

public class Q4_DailyBalances {
    public static double[] computeDailyBalances(double initialCapital, double[] factors) {
        if (!Double.isFinite(initialCapital)
                || !Arrays.stream(factors).allMatch(Double::isFinite)) {
            throw new IllegalArgumentException();
        }

        double[] balances = factors.clone();
        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        if (!Arrays.stream(balances).allMatch(Double::isFinite)) {
            throw new ArithmeticException();
        }
        return balances;
    }
}
