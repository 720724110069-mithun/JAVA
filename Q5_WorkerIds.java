import java.util.Arrays;
import java.util.Locale;

public class Q5_WorkerIds {
    public static void initWorkerIds(String[] workerIds, String prefix) {
        if (workerIds.length >= 10000) {
            Arrays.parallelSetAll(workerIds,
                    i -> prefix + "-" + String.format(Locale.ROOT, "%03d", i));
        } else {
            Arrays.setAll(workerIds,
                    i -> prefix + "-" + String.format(Locale.ROOT, "%03d", i));
        }
    }
}
