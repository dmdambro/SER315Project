package Controller;

import Model.Users.User;
import Model.GameMasterModel;
import View.GameMasterView;

public class GameMasterController {

    //== ATTRIBUTES ==//
    private final User user;
    private final GameMasterView view;
    private final GameMasterModel model;

    //== CONSTRUCTOR ==//
    public GameMasterController(User user, GameMasterView view, GameMasterModel model) {
        this.user = user;
        this.view = view;
        this.model = model;
    }

    //== GAMEMASTER START ==//
    public void start() {

        view.displayWelcome(user.getUsername());

        // Display GameMaster menu
        view.displayMessage("1. View Assigned Rooms");
        view.displayMessage("2. View Team Progress");
        view.displayMessage("3. Provide Hints");
        view.displayMessage("4. Monitor Reservations");
        view.displayMessage("5. Logout");

        // Get Response
        int selection = view.getSelection();

        // Handle Selection
        switch (selection) {

            case 1:
                //viewAssignedRooms();
                break;

            case 2:
                //viewTeamProgress();
                break;

            case 3:
                //provideHints();
                break;

            case 4:
                //monitorReservations();
                break;

            case 5:
                //logout();
                return;

            default:
                view.displayError("Invalid selection. Please try again.");
                break;
        }

        start();
    }

}