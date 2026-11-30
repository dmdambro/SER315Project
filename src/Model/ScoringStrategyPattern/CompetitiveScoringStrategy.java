package Model.ScoringStrategyPattern;

import Model.Session.Statistic;

public class CompetitiveScoringStrategy implements ScoringStrategy {

    private final int hintPenalty = 40;
    private final int failedAttemptPenalty = 10;
    private final int minutePenalty = 5;
    private final int completionBonus = 200;

    @Override
    public int calculateFinalScore(Statistic statistic) {
        int score = statistic.getBaseScore()
                - statistic.getNumHintsUsed() * hintPenalty
                - statistic.getTotalFailedAttempts() * failedAttemptPenalty
                - statistic.getRoomDurationMinutes() * minutePenalty;

        if (statistic.isPuzzleSolved()) {
            score += completionBonus;
        }

        // score changes based on difficulty 1-4
        double difficultyMultiplier = 1.0 + (statistic.getRoomDifficulty() - 1) * 0.25;
        return Math.max(0, (int) Math.round(score * difficultyMultiplier));
    }

    @Override
    public String toString() {
        return "Competitive";
    }
}
