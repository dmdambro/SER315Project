package Controller;

import Model.AdminModel;
import Model.ScoringStrategyPattern.CompetitiveScoringStrategy;
import Model.ScoringStrategyPattern.StandardScoringStrategy;
import Model.Users.User;
import View.AdminView;

public class AdminController {

    //== ATTRIBUTES ==//
    private final User user;
    private final AdminView view;
    private final AdminModel model;
    private static final String GREEN = "\u001B[32m";
    private static final String RESET = "\u001B[0m";

    //== CONSTRUCTOR ==//
    public AdminController(User user, AdminView view, AdminModel model) {
        this.user = user;
        this.view = view;
        this.model = model;
    }

    //== ADMIN START ==//
    public void start() {

        view.displayWelcome(user.getUsername());

        // Display admin menu
        // I think these big blocks can be their own methods in the view,
        // so we reduce the amount of code present in the controller (since it routes other stuff too)
        view.displayMessage("1. Manage Rooms");
        view.displayMessage("2. Manage Puzzles");
        view.displayMessage("3. Manage Hints");
        view.displayMessage("4. Manage Reservations");
        view.displayMessage("5. Manage Leaderboard");
        view.displayMessage("6. Logout");

        // Get Response
        int selection = view.getSelection();

        // Handle Selection
        switch (selection) {

            case 1:
                manageRooms();
                break;

            case 2:
                managePuzzles();
                break;

            case 3:
                manageHints();
                break;

            case 4:
                manageReservations();
                break;

            case 5:
                manageLeaderboard();
                break;

            case 6:
                logout();
                return;

            default:
                view.displayError("Invalid selection. Please try again.");
                break;
        }

        start();
    }

    //== METHODS ==//
    public void logout() {
        //Create logout
    }

    public void addHint(){
        //Add hint
    }

    public void manageHints() {
        view.displayMessage("Managing Hints"); // skeleton
    }

    public void removeHint() {
        //Remove hint
    }

    public void managePuzzles() {
        view.displayMessage("Managing Puzzles"); // skeleton
    }

    public void addPuzzle() {
        //Add puzzle
    }

    public void removePuzzle() {
        //Remove puzzle
    }

    public void manageRooms() {
        //Manage rooms menu
        view.displayMessage("1. Add Room");
        view.displayMessage("2. Remove Room");
        view.displayMessage("3. Change Room Scoring Strategy");

        // Get Response
        int selection = view.getSelection();

        // Handle Selection
        switch (selection) {

            case 1:
                addRoom();
                break;

            case 2:
                removeRoom();
                break;

            case 3:
                changeStrategy();
                break;

            default:
                view.displayError("Invalid selection. Please try again.");
                break;
        }
    }

    public void addRoom() {

    }

    public void removeRoom() {

    }

    public void changeStrategy() {
        view.displayRooms(model.getRooms());
        int roomID = view.getRoomId();

        view.displayMessage("\nSelect new scoring strategy: ");
        view.displayMessage("1. Standard");
        view.displayMessage("2. Competitive");

        int selection = view.getSelection();

        switch (selection) {
            case 1:
                model.getRoom(roomID).setScoringStrategy(new StandardScoringStrategy());
                break;
            case 2:
                model.getRoom(roomID).setScoringStrategy(new CompetitiveScoringStrategy());
        }

        view.displayMessage(GREEN + "Room " + roomID + " scoring strategy successfully changed\n" + RESET);

    }

    //Manage leaderboard
    public void manageLeaderboard() {
        view.displayLeaderboard();
    }

    public void manageReservations() {
        view.displayMessage("Managing Reservations"); // skeleton
        //Manage Reservations
    }
}
