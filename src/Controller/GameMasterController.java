package Controller;

import Model.Reservations.Reservation;
import Model.Reservations.Status;
import Model.Session.ActiveSession;
import Model.Users.User;
import Model.GameMasterModel;
import View.GameMasterView;

import java.util.ArrayList;
import java.util.List;

public class GameMasterController {

    //== ATTRIBUTES ==//
    private final User user;
    private final GameMasterView view;
    private final GameMasterModel model;
    private static final String GREEN = "\u001B[32m";
    private static final String RESET = "\u001B[0m";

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
        view.displayMessage("1. View Reservations");
        view.displayMessage("2. View Team Progress");
        view.displayMessage("3. Start Reservation");
        view.displayMessage("4. Monitor Reservations"); // shows active sessions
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
                startReservation();
                break;

            case 4:
                monitorReservations();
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

    public void startReservation() {
        view.displayMessage("Today's Reservations: ");
        List<Reservation> reservations = List.copyOf(model.getTodayReservations());
        List<Reservation> pendingReservations = new ArrayList<>();

        // only reservations that are not started
        for (Reservation r : reservations) {
            if (r.getStatus() == Status.RESERVED) {
                pendingReservations.add(r);
            }
        }

        int size = pendingReservations.size();
        view.displayReservations(pendingReservations);

        view.displayMessage("Select a Reservation to Start (0 to exit):");

        int choice = getChoice(size);
        if (choice == -1) return;

        model.startSession(pendingReservations.get(choice));

        view.displayMessage(GREEN + "Reservation started." + RESET);
    }

    public void monitorReservations() {
        List<ActiveSession> sessions = model.getActiveSessions();
        int size = sessions.size();
        view.displayMessage("Active Sessions:");
        view.displaySessions(sessions);

        view.displayMessage("Select a room to view (0 to exit):");

        int choice = getChoice(size);
        if (choice == -1)
            return;

        ActiveSession session = sessions.get(choice);
        view.displayMessage("Selected Session: " + session.getSessionId());
        view.displaySessionOptions();
        choice = getChoice(2);

        if (choice == -1) return;

        switch (choice) {
            case 0:
                view.displayMessage(GREEN + "Hint provided. (NOT FUNCTIONAL)" + RESET);
                model.provideHint(session, "PLACEHOLDER HINT");
                break;
            case 1:
                String status = view.getSessionStatus();
                model.setSessionStatus(session, status);
                break;
        }
    }

    // choice helper
    private int getChoice(int size) {
        int choice = view.getSessionId();
        while (choice > size || choice < 0) {
            view.displayError("Invalid selection. Please try again.");
            choice = view.getSessionId();
        }
        return choice - 1;
    }

}