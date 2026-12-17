import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.EnumMap;
import java.util.Map;

public class Main {
    private enum State {
        DANGER,
        DORMANT,
        OUVERTURE,
        REVEIL,
        STABLE
    }

    public static void main(String[] args) throws IOException {
        Map<State, Integer> counts = new EnumMap<>(State.class);
        for (State state : State.values()) {
            counts.put(state, 0);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] values = line.trim().split("\\s+");
                if (values.length != 3) {
                    throw new IllegalArgumentException("Expected three temperatures on each line");
                }

                int first = Integer.parseInt(values[0]);
                int second = Integer.parseInt(values[1]);
                int third = Integer.parseInt(values[2]);
                counts.merge(classify(first, second, third), 1, Integer::sum);
            }
        }

        for (State state : State.values()) {
            String label = state == State.REVEIL ? "RÉVEIL" : state.name();
            System.out.println(label + ": " + counts.get(state));
        }
    }

    private static State classify(int first, int second, int third) {
        long delta = (long) Math.max(first, Math.max(second, third))
                - Math.min(first, Math.min(second, third));

        if (first > 0 && (long) third <= (long) first - 6) {
            return State.DANGER;
        }
        if (first == second && second == third) {
            return first <= 0 ? State.DORMANT : State.STABLE;
        }
        if (first < second && second < third) {
            return delta <= 10 ? State.REVEIL : State.OUVERTURE;
        }
        return State.STABLE;
    }
}
