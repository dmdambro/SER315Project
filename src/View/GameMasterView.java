
package View;

//== IMPORTS ==//
import java.util.List;
import java.util.Scanner;

public class GameMasterView {

    //== ATTRIBUTES ==//
    private Scanner scnr;

    public GameMasterView(Scanner sncr) {
        this.scnr = sncr;
    }

    //== GENERAL DISPLAY METHODS ==//

    public void displayWelcome(String username) {
        System.out.println("Welcome " + username + "!");
        System.out.println("====== GameMaster View ======");
    }

    public void displayMessage(String msg) {
        System.out.println(msg);
    }

    public void displayError(String msg) {
        System.out.println("ERROR: " + msg);
    }

    public int getSelection() {
        return Integer.parseInt(scnr.nextLine());
    }

    //== SESSION METHODS ==//
/*
    public int getSessionId() {
        // Get session ID from GameMaster
        return 0;
    }

    public void displaySessions(List<ActiveSession> rooms) {
        // Display available or assigned active sessions
    }

    public void displaySessionProgress(ActiveSession session) {
        // Display progress for a specific session
    }
 */
}
