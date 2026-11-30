package Model.Rooms;

//== IMPORTS ==//
//none

public class Hint {

    //== ATTRIBUTES ==//
    private final String hintContent;
    private final int hintPriority;

    //== METHODS ==//
    public Hint(String hintContent, int hintPriority) {

        this.hintContent = hintContent;
        this.hintPriority = hintPriority;
    }

    //== GETTERS ==//
    public String getHintContent() { return hintContent; }
    public int getHintPriority() { return hintPriority; }
}

