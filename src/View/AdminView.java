package View;

//== IMPORTS ==//
import Model.Rooms.Puzzle;
import Model.Rooms.Room;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class AdminView {

    private final Scanner scnr;
    private static final String RED = "\u001B[41m";
    private static final String RESET = "\u001B[0m";

    public AdminView(Scanner sncr) {
        this.scnr = sncr;
    }

    //== GENERAL DISPLAY METHODS ==//

    public void displayWelcome(String username) {
        System.out.println("Welcome " + username + "!");
        System.out.println("====== Admin View ======");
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

    public LocalDateTime getDateTime() {
        System.out.print("Enter reservation date and time (yyyy-MM-ddTHH:mm): ");
        return LocalDateTime.parse(scnr.nextLine());
    }

    public int getRoomId() {
        System.out.print("Enter Room ID: ");
        return parseInt();
    }

    public void displayRooms(List<Room> rooms) {
        //TODO Display all rooms
        for (Room room : rooms) {
            System.out.println("Room " + room.getRoomId() + ":");
            System.out.println("        - Theme: " + room.getTheme());
            System.out.println("        - Difficulty: " + room.getDifficulty());
        }
    }

    public void displayLeaderboard() {
        System.out.println("=======Leaderboard=======");
        System.out.println("DISPLAY LEADERBOARD HERE");
        System.out.println("=========================");

    }

    public void displayStatistics() {
        System.out.println("======Leaderboard======");
        System.out.println("DISPLAY STATISTICS HERE");
        System.out.println("=======================");
    }

    //== HINT METHODS ==//

    public String getHintContent() {
        System.out.print("Enter hint content: ");
        return scnr.nextLine();
    }

    public int getHintPriority() {
        System.out.print("Enter hint priority: ");
        return parseInt();
    }

    //== ROOM METHODS ==//

    public void displayRoom(Room room) {
        //TODO Display room information
    }

    public String getRoomTheme() {
        System.out.print("Enter room theme: ");
        return scnr.nextLine();
    }

    public int getRoomTimeLimit() {
        System.out.print("Enter room time limit (minutes): ");
        return parseInt();
    }

    public int getRoomDifficulty() {
        System.out.print("Enter room difficulty: ");
        return parseInt();
    }

    public int getRoomAgeLimit() {
        System.out.print("Enter minimum age: ");
        return parseInt();
    }

    public boolean getRoomWaiverReq() {
        System.out.print("Does this room require a waiver? (true/false): ");
        return Boolean.parseBoolean(scnr.nextLine());
    }

    public int getRoomCapacity() {
        System.out.print("Enter room capacity: ");
        return parseInt();
    }

    //== PUZZLE METHODS ==//

    public void displayPuzzleInfo(Puzzle puzzle) {
        //TODO display puzzle info
    }

    public String getPuzzleAnswer() {
        System.out.print("Enter Puzzle Answer: ");
        return scnr.nextLine();
    }

    public String getPuzzlePrompt() {
        System.out.print("Enter Puzzle Prompt: ");
        return scnr.nextLine();
    }

    public int getPuzzleDifficulty() {
        System.out.print("Enter Puzzle Answer: ");
        return parseInt();
    }

    public int getPuzzleRoom() {
        System.out.print("Enter Puzzle's Room: ");
        return parseInt();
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
}
