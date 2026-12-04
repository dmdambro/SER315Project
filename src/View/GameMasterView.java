
package View;

//== IMPORTS ==//
import Model.Reservations.Reservation;
import Model.Session.ActiveSession;
import Model.Session.Observer.SessionObserver;

import java.util.List;
import java.util.Scanner;

public class GameMasterView implements SessionObserver {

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

    public int getSessionId() {
        // Get session ID from GameMaster
        return parseInt();
    }

    public void displaySessions(List<ActiveSession> sessions) {
        // Display available or assigned active sessions
        for (int i = 0; i < sessions.size(); i++) {
            ActiveSession session = sessions.get(i);
            System.out.println("[" + (i+1) + "] Session ID: " + session.getSessionId());
            System.out.println("       - Session Status: " + session.getSessionProgress());
            System.out.println("       - Current Puzzle: " + session.getPuzzleNumber());
            System.out.println("");
        }
    }

    // displays start and update session options for gm
    public void displaySessionOptions() {
        System.out.println("1. Provide Hint");
        System.out.println("2. Update Session");
        System.out.println("0. Exit");
    }

    public String getSessionStatus() {
        System.out.print("Enter session status: ");
        return scnr.nextLine();
    }

    public void displayReservations(List<Reservation> reservations) {
        for (int i = 0; i < reservations.size(); i++) {
            Reservation reservation = reservations.get(i);
            System.out.println("["+ (i + 1) + "] Reservation ID: " + reservation.getReservationID());
            System.out.println("       - Customer Name: " + reservation.getTeam());
            System.out.println("       - Team: " + reservation.getTeam());
            System.out.println("");
        }
    }

    public void displaySessionProgress(ActiveSession session) {
        // Display progress for a specific session
    }

    @Override
    public void update(ActiveSession session) {
        String puzzle = session.isComplete() ? "done" : session.getPuzzleNumber() + "/" + session.getTotalPuzzles();

        // super basic let the gm know a change happened in session # x
        // should be in view?
        System.out.println("[GM] Session #" + session.getSessionId());
    }

    private int parseInt() {
        while (true) {
            System.out.print(">> ");
            String input = scnr.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Try Again");
            }
        }
    }
}
