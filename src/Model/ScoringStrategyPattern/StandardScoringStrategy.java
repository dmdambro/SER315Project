package Model.ScoringStrategyPattern;

import Model.Session.Statistic;

public class StandardScoringStrategy implements ScoringStrategy {

    private final int hintPenalty = 10;
    private final int failedAttemptPenalty = 5;
    private final int minutePenalty = 1;
    private final int completionBonus = 100;

    @Override
    public int calculateFinalScore(Statistic statistic) {
        int score = statistic.getBaseScore()
                - statistic.getNumHintsUsed() * hintPenalty
                - statistic.getTotalFailedAttempts() * failedAttemptPenalty
                - statistic.getRoomDurationMinutes() * minutePenalty;

        if (statistic.isPuzzleSolved()) {
            score += completionBonus;
        }

        double difficultyMultiplier = 1.0 + (statistic.getRoomDifficulty() - 1) * 0.25;
        return Math.max(0, (int) Math.round(score * difficultyMultiplier));
    }

    @Override
    public String toString() {
        return "Standard";
    }
}
