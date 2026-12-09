package sockmatch;

import java.util.List;
import java.util.function.ToIntFunction;

public final class SockMatcher {
    private static final int PATTERN_WEIGHT = 25;
    private static final int COLOR_WEIGHT = 20;
    private static final int MATERIAL_WEIGHT = 20;
    private static final int SIZE_WEIGHT = 20;
    private static final int SIZE_PENALTY_PER_POINT = 4;
    private static final int WARMTH_WEIGHT = 15;
    private static final int WARMTH_PENALTY_PER_POINT = 3;
    private static final int MATCH_BONUS = 5;
    private static final int PERFECT_MATCH_SCORE = 100;

    private static final List<Scorer> SCORERS = List.of(
            points(Sock::hasSamePattern, PATTERN_WEIGHT),
            points(Sock::hasSameColor, COLOR_WEIGHT),
            points(Sock::hasSameMaterial, MATERIAL_WEIGHT),
            closenessScore(Sock::size, SIZE_WEIGHT, SIZE_PENALTY_PER_POINT),
            closenessScore(Sock::warmth, WARMTH_WEIGHT, WARMTH_PENALTY_PER_POINT),
            points(Sock::seemsIdentical, MATCH_BONUS)
    );

    private SockMatcher() {
        /* This utility class should not be instantiated */
    }

    private static int computeCompatibilityScore(Sock a, Sock b) {
        return SCORERS.stream()
                .mapToInt(s -> s.score(a, b))
                .sum();
    }

    private static Scorer points(Matcher matcher, int score) {
        return (a, b) -> matcher.match(a, b) ? score : 0;
    }

    private static Scorer closenessScore(ToIntFunction<Sock> value, int weight, int penaltyPerPoint) {
        return (a, b) -> Math.max(0, weight - Math.abs(value.applyAsInt(a) - value.applyAsInt(b)) * penaltyPerPoint);
    }

    public static boolean isPair(Sock a, Sock b) {
        return computeCompatibilityScore(a, b) >= PERFECT_MATCH_SCORE;
    }

    @FunctionalInterface
    private interface Scorer {
        int score(Sock a, Sock b);
    }

    @FunctionalInterface
    private interface Matcher {
        boolean match(Sock a, Sock b);
    }
}