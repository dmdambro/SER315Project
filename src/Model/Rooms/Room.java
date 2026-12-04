package Model.Rooms;

//== IMPORTS ==//
import Model.ScoringStrategyPattern.ScoringStrategy;
import Model.ScoringStrategyPattern.StandardScoringStrategy;
import Model.Session.Statistic;

import java.util.ArrayList;
import java.util.List;

public class Room {

    //== ATTRIBUTES ==//
    private final int roomId;
    private final String theme;
    private int timeLimitMinutes;
    private int difficulty; // Example scale: 1 (easy) to 4 (expert)
    private int maxPlayers;
    private int ageLimit; // Minimum age
    private ScoringStrategy strategy;
    private List<Puzzle> puzzles = new ArrayList<>();
    private boolean requiresWaiver = false;

    //== CONSTRUCTOR ==//
    public Room(int roomId, String theme, int timeLimitMinutes, int difficulty,
                int maxPlayers, int ageLimit, List<Puzzle> puzzles) {

        if (timeLimitMinutes <= 0 || maxPlayers <= 0) {
            throw new IllegalArgumentException("Time limit and max players must be positive.");
        }
        if (difficulty < 1 || difficulty > 4) {
            throw new IllegalArgumentException("Difficulty must be between 1 and 4.");
        }
        if (ageLimit < 0) {
            throw new IllegalArgumentException("Age limit must be positive.");
        }
        this.roomId = roomId;
        this.theme = theme;
        this.timeLimitMinutes = timeLimitMinutes;
        this.difficulty = difficulty;
        this.maxPlayers = maxPlayers;
        this.ageLimit = ageLimit;
        this.strategy = new StandardScoringStrategy();
        if (puzzles != null) this.puzzles.addAll(puzzles);
    }

    //== GETTERS ==//
    public int getRoomId() { return roomId; }
    public String getTheme() { return theme; }
    public int getTimeLimitMinutes() { return timeLimitMinutes; }
    public int getDifficulty() { return difficulty; }
    public int getMaxPlayers() { return maxPlayers; }
    public int getAgeLimit() { return ageLimit; }
    public boolean requiresWaiver() { return requiresWaiver; }
    public ScoringStrategy getScoringStrategy() { return strategy; }
    public List<Puzzle> getPuzzles() { return puzzles; }

    //== SETTERS ==//
    public void addPuzzle(Puzzle puzzle) {
        puzzles.add(puzzle);
    }

    public void setRequiresWaiver(boolean requiresWaiver) {
        this.requiresWaiver = requiresWaiver;
    }

    public void setScoringStrategy(ScoringStrategy strategy) {
        this.strategy = strategy;
    }

    public int calculateScore(Statistic statistic) {
        return strategy.calculateFinalScore(statistic);
    }
}