
package View;

//== IMPORTS ==//
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class CustomerView {

    //== ATTRIBUTES ==//
    private Scanner scnr;

    public CustomerView(Scanner sncr) {
        this.scnr = sncr;
    }

    //== GENERAL DISPLAY METHODS ==//

    public void displayWelcome(String username) {
        System.out.println("Welcome " + username + "!");
        System.out.println("====== Customer View ======");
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

    /*
    public LocalDateTime getDateTime() {
        // Get reservation date and time from customer
        return null;
    }

    public int getRoomId() {
        // Get room ID from customer
        return 0;
    }

    public void displayRooms(List<Room> rooms) {
        // Display available rooms
    }

    //== WAIVER METHODS ==//

    public void displayWaiver() {
        // Display waiver information
    }

    public boolean signWaiver() {
        // Ask customer to agree to and sign waiver
        return false;
    }

    //== LEADERBOARD AND RESULTS METHODS ==//

    public void displayLeaderboard(Leaderboard leaderboard) {
        // Display leaderboard information
    }

    public void displaySessionResults(Statistic stats) {
        // Display session statistics/results
    }

    //== PUZZLE AND HINT METHODS ==//

    public void displayPuzzle(Puzzle puzzle) {
        // Display puzzle information
    }

    public String getAnswer() {
        // Get customer's answer to puzzle
        return null;
    }

    public void displayHint(Hint hint) {
        // Display hint information
    }
    */
}

