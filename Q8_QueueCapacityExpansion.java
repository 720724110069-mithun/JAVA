import java.util.Arrays;

public class Q8_QueueCapacityExpansion {
    static class Event {
    }

    public static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException();
        }
        return Arrays.copyOf(current, newCapacity);
    }
}
