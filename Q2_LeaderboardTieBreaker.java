import java.util.Arrays;
import java.util.Comparator;

public class Q2_LeaderboardTieBreaker {
    public static void rankPlayers(String[] players, int[] scores) {
        if (players.length != scores.length) {
            throw new IllegalArgumentException();
        }

        Integer[] indexes = new Integer[players.length];
        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                int result = Integer.compare(scores[b], scores[a]);
                if (result != 0) {
                    return result;
                }
                return players[a].compareToIgnoreCase(players[b]);
            }
        });

        String[] result = new String[players.length];
        for (int i = 0; i < indexes.length; i++) {
            result[i] = players[indexes[i]];
        }
        System.arraycopy(result, 0, players, 0, players.length);
    }
}
