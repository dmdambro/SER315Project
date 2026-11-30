package Model.Rooms;


//== IMPORTS ==//
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Puzzle {

    //== ATTRIBUTES ==//
    private final int puzzleId;
    private final String prompt;
    private final String answer;
    private int difficultyRating;
    private int pointValue;
    private List<Hint> hints = new ArrayList<>();

    //== CONSTRUCTOR ==//
    public Puzzle(int puzzleId, String prompt, String answer,
                  int difficultyRating, int pointValue, List<Hint> hints) {

        this.puzzleId = puzzleId;
        this.prompt = prompt;
        this.answer = answer;
        this.difficultyRating = difficultyRating;
        this.pointValue = pointValue;
        if (hints != null) this.hints.addAll(hints);
        this.hints.sort(Comparator.comparingInt(Hint::getHintPriority));
    }

    //== GETTERS ==//
    public int getPuzzleId() { return puzzleId; }
    public String getPrompt() { return prompt; }
    public int getDifficultyRating() { return difficultyRating; }
    public int getPointValue() { return pointValue; }

    //== METHODS ==//
    public boolean isCorrectAnswer(String attempt) {
        return attempt != null && answer.equalsIgnoreCase(attempt.trim());
    }

    public Hint getHint(int index) {
        return index >= 0 && index < hints.size() ? hints.get(index) : null;
    }
}
