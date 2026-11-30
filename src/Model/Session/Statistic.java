package Model.Session;

public class Statistic {

    //== ATTRIBUTES ==//
    private final int sessionId;
    private final int roomDurationMinutes;
    private final boolean puzzleSolved;
    private final int numHintsUsed;
    private final int totalFailedAttempts;
    private final int totalAttempts;
    private final int completedPuzzles;
    private final int roomDifficulty;
    private final int baseScore;
    private int finalScore;

    //== CONSTRUCTOR ==//
    public Statistic(int sessionId, int roomDurationMinutes, boolean puzzleSolved,
                     int numHintsUsed, int totalFailedAttempts, int totalAttempts,
                     int completedPuzzles, int roomDifficulty, int baseScore) {
        this.sessionId = sessionId;
        this.roomDurationMinutes = roomDurationMinutes;
        this.puzzleSolved = puzzleSolved;
        this.numHintsUsed = numHintsUsed;
        this.totalFailedAttempts = totalFailedAttempts;
        this.totalAttempts = totalAttempts;
        this.completedPuzzles = completedPuzzles;
        this.roomDifficulty = roomDifficulty;
        this.baseScore = baseScore;
    }

    //== GETTERS ==//
    public int getSessionId() { return sessionId; }
    public int getRoomDurationMinutes() { return roomDurationMinutes; }
    public boolean isPuzzleSolved() { return puzzleSolved; }
    public int getNumHintsUsed() { return numHintsUsed; }
    public int getTotalFailedAttempts() { return totalFailedAttempts; }
    public int getTotalAttempts() { return totalAttempts; }
    public int getCompletedPuzzles() { return completedPuzzles; }
    public int getRoomDifficulty() { return roomDifficulty; }
    public int getBaseScore() { return baseScore; }
    public int getFinalScore() { return finalScore; }
    public void setFinalScore(int finalScore) { this.finalScore = finalScore; }
}
