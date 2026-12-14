import java.util.Arrays;

public class Tie {

    public static void main(String[] args) {

        String[] players = {"John", "alice", "Bob", "David"};
        int[] scores = {90, 100, 90, 80};

        Integer[] index = {0, 1, 2, 3};

        Arrays.sort(index, (a, b) -> {

            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            return players[a].compareToIgnoreCase(players[b]);
        });

        for (int i : index) {
            System.out.println(players[i] + " - " + scores[i]);
        }
    }
}
