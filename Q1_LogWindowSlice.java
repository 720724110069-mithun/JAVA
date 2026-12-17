import java.util.Arrays;

public class Q1_LogWindowSlice {
    public static double[] extractWindow(double[] samples, int start, int end) {
        if (start < 0 || start > end) {
            throw new IllegalArgumentException();
        }
        return Arrays.copyOfRange(samples, start, end);
    }
}
