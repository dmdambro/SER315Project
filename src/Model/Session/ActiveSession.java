package Model.Session;

import Model.Reservations.Reservation;
import Model.Rooms.Puzzle;
import Model.Rooms.Room;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class ActiveSession {

    //== ATTRIBUTES ==//
    private final int sessionId;
    private String status;
    private Puzzle currentPuzzle;
    private String sessionProgress;
    private final Reservation reservation;
    private final LocalDateTime startTime; // used to calc roomDuration
    private LocalDateTime endTime;
    private String lastGMHint;

    // things to write a Statistic with added on as it goes
    private int puzzleIndex = 0; // used to get the current puzzle from the room (from reservation)
    private int numHintsUsed = 0;
    private int failedAttempts = 0;
    private int totalAttempts = 0;
    private int baseScore = 0;
    private int currHintIndex = 0;

    public ActiveSession(int sessionId, Reservation reservation) {
        this.sessionId = sessionId;
        this.reservation = reservation;
        this.startTime = LocalDateTime.now();
        this.status = "IN_PROGRESS";
        List<Puzzle> puzzles = reservation.getRoom().getPuzzles();
        this.currentPuzzle = puzzles.isEmpty() ? null : puzzles.get(0);
        this.sessionProgress = "Session started";
        this.lastGMHint = "";
    }

    public void attempt(boolean correct) {
        if (correct) {
            this.totalAttempts++;
        } else {
            this.failedAttempts++;
            this.totalAttempts++;
        }
    }

    public void useHint() {
        this.numHintsUsed++;
    }

    public void completePuzzle(int points) {
        this.baseScore += points;
        puzzleIndex++;
        List<Puzzle> puzzles = getRoom().getPuzzles();
        if (puzzleIndex < puzzles.size()) {
            currentPuzzle = puzzles.get(puzzleIndex);
        } else {
            currentPuzzle = null;
            this.endTime = LocalDateTime.now();
        }
    }

    public boolean isComplete() {
        return currentPuzzle == null;
    }

    // other stuff probably don't need to implement for our activity workflow

    // == SETTERS ==
    public void setStatus(String status) {
        this.status = status;
    }
    public void setSessionProgress(String sessionProgress) {
        this.sessionProgress = sessionProgress;
    }
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
    public void setLastGMHint(String hint) {
        this.lastGMHint = hint;
    }

    //== GETTERS ==
    public int getSessionId() {
        return sessionId;
    }
    public Reservation getReservation() {
        return reservation;
    }
    public Room getRoom() {
        return reservation.getRoom();
    }
    public String getStatus() {
        return status;
    }
    public Puzzle getCurrentPuzzle() {
        return currentPuzzle;
    }
    public String getSessionProgress() {
        return sessionProgress;
    }
    public int getPuzzleNumber() {
        return puzzleIndex + 1;
    }
    public int getTotalPuzzles() {
        return getRoom().getPuzzles().size();
    }
    public int getCompletedPuzzles() {
        return puzzleIndex;
    }
    public int getNumHintsUsed() {
        return numHintsUsed;
    }
    public int getFailedAttempts() {
        return failedAttempts;
    }
    public int getTotalAttempts() {
        return totalAttempts;
    }
    public int getBaseScore() {
        return baseScore;
    }
    public String getLastGMHint() { return this.lastGMHint; }

    public int getTotalTime() {
        return (int)Duration.between(startTime, endTime).toMinutes();
    }
    public int getCurrHintIndex() {
        return currHintIndex;
    }
}
