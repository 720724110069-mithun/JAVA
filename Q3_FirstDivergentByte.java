import java.util.Arrays;

public class Q3_FirstDivergentByte {
    public static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }
}
