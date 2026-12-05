package View;

//== IMPORTS ==//
import Model.Leaderboard;
import Model.Reservations.Reservation;
import Model.Rooms.Hint;
import Model.Rooms.Puzzle;
import Model.Rooms.Room;
import Model.Session.ActiveSession;
import Model.Session.Observer.SessionObserver;
import Model.Session.Statistic;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class CustomerView implements SessionObserver {

    //== ATTRIBUTES ==//
    private final Scanner scnr;
    private static final String RED = "\u001B[41m";
    private static final String GREEN = "\u001B[32m";
    private static final String RESET = "\u001B[0m";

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
        System.out.println(RED + "ERROR: " + msg + RESET);
    }

    public int getSelection() {
        return parseInt();
    }

    //== RESERVATION METHODS ==//

    public int getRoomId() {
        System.out.print("Enter Room ID: ");
        return parseInt();
    }

    public void displayRooms(List<Room> rooms) {
        System.out.println("--- Rooms ---");
        for (Room room : rooms) {
            System.out.println(room.getRoomId() + ": " + room.getTheme() + " (max " + room.getMaxPlayers() + ")");
        }
    }

    public void displayRoomDetails(Room room) {
        System.out.println("--- Room " + room.getRoomId() + " ---");
        System.out.println("Theme: " + room.getTheme());
        System.out.println("Max players: " + room.getMaxPlayers());
        System.out.println("Age limit: " + room.getAgeLimit());
        System.out.println("Time limit: " + room.getTimeLimitMinutes() + " min");
        System.out.println("Difficulty: " + room.getDifficulty());
        System.out.println();
    }

    public boolean askYesNo(String prompt) {
        System.out.print(prompt + " (y/n): ");
        while (true) {
            String input = scnr.nextLine().trim().toLowerCase();
            if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes")) {
                return true;
            } else if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase(("no"))) {
                return false;
            }
            displayError("Invalid input. Try Again");
            System.out.print(">> ");
        }
    }

    public String getTeamName() {
        System.out.print("Enter team name: ");
        return scnr.nextLine().trim();
    }

    public int getTeamSize() {
        System.out.print("Enter number of team members: ");
        return parseInt();
    }

    public String getMemberName(int memberNumber) {
        System.out.print("Enter name for member " + memberNumber + ": ");
        return scnr.nextLine().trim();
    }

    public LocalDate getMemberBirthdate(int memberNumber) {
        System.out.print("Enter birthdate for member " + memberNumber + " (yyyy-MM-dd): ");
        while (true) {
            try {
                return LocalDate.parse(scnr.nextLine().trim());
            } catch (DateTimeParseException e) {
                displayError("Invalid time format. Ensure format is in yyyy-MM-dd (e.g. 2000-01-01)");
            }
            System.out.print(">> ");
        }
    }

    public void displayAvailableTimes(List<LocalDateTime> times) {
        if (times == null || times.isEmpty()) {
            displayError("No available times.");
            return;
        }
        System.out.println("--- Available times ---");
        for (int i = 0; i < times.size(); i++) {
            System.out.println((i + 1) + ". " + times.get(i));
        }
    }

    public int getTimeSelection(int maxIndex) {
        System.out.print("Select a time (1-" + maxIndex + "): ");
        int timeIndex;
        while ((timeIndex = parseInt()) < 1 || timeIndex > maxIndex) {
            displayError("Invalid selection. Please try again.");
        }
        return timeIndex;
    }

    public void displayReservationConfirmation(Reservation reservation) {
        System.out.println(GREEN + "Reservation confirmed!" + RESET);
        System.out.println("ID: " + reservation.getReservationID());
        System.out.println("Room: " + reservation.getRoom().getRoomId());
        System.out.println("Time: " + reservation.getDateTime());
        System.out.println("Team: " + reservation.getTeam().getTeamName());
        System.out.println();
    }

    public int getReservationStepChoice() {
        System.out.println("--- Options ---");
        System.out.println("1. Continue");
        System.out.println("2. Change room");
        System.out.println("3. Cancel reservation");
        int step = parseInt();
        // ensure input is always within range 1-3 and not some other ASCII value
        while (step < 1 || step > 3) {
                displayError("Invalid Input. Try Again");
                step = parseInt();
            }
        return step;
    }

    public int getReservationNoTimeChoice() {
        displayMessage("--- Options ---");
        displayMessage("1. Change room");
        displayMessage("2. Cancel reservation");

        // CHECK FOR VALID INPUT
        int step;
        while ((step = parseInt()) < 1 || step > 2) {
            displayError("Invalid input. Try again");
        }
        return step;
    }

    public void displayPuzzle(ActiveSession session) {
        System.out.println("----- Puzzle " + session.getPuzzleNumber() + "/" + session.getTotalPuzzles() + " -----");
        System.out.println(session.getCurrentPuzzle().getPrompt());
    }

    public String getPlayerAnswer() {
        System.out.print(">> ");
        return scnr.nextLine().trim();
    }

    @Override
    public void update(ActiveSession session) {
        String progress = session.getSessionProgress();
        if (progress.equalsIgnoreCase("Session started")
                || progress.equalsIgnoreCase("Escaped")
                || progress.equalsIgnoreCase("Session over")
        ) {
            System.out.println("[Player] Session #" + session.getSessionId() + " | " + progress);
        }
        if (progress.equalsIgnoreCase("GM Hint")) {
            System.out.println("[Player] Session #" + session.getSessionId() + " | GM Provided Hint: " + session.getLastGMHint());
        }
    }

    public void displayStatistics(Statistic stat) {
        System.out.println("Session " + stat.getSessionId() + " Statistics:");
        System.out.println("        - Difficulty : " + stat.getRoomDifficulty());
        System.out.println("        - Completion time : " + stat.getRoomDurationMinutes() + " minutes");
        System.out.println("        - Hints used : " + stat.getNumHintsUsed());
        System.out.println("        - Failed attempts : " + stat.getTotalFailedAttempts() + "/" + stat.getTotalAttempts());
        System.out.println("        - Puzzles completed : " + stat.getCompletedPuzzles());
        System.out.println("        - Final Score : " + stat.getFinalScore());
    }

    private int parseInt() {
        while (true) {
            System.out.print(">> ");
            String input = scnr.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                displayError("Invalid input. Try Again");
            }
        }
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
    
}

