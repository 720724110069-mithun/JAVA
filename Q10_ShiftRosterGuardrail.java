import java.util.Arrays;
import java.util.List;

public class Q10_ShiftRosterGuardrail {
    public static List<String> resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }

    public static void main(String[] args) {
        String[] roster = {"ADMIN", "MANAGER"};
        List<String> view = resetShiftRoster(roster, "OPEN");

        view.set(0, "CLOSED");

        if (!"CLOSED".equals(roster[0])) {
            throw new AssertionError();
        }

        try {
            view.add("NEW");
            throw new AssertionError();
        } catch (UnsupportedOperationException expected) {
        }
    }
}
