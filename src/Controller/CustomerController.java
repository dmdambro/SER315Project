package Controller;

import Model.Users.User;
import Model.CustomerModel;
import View.CustomerView;

public class CustomerController {

    //== ATTRIBUTES ==//
    private final User user;
    private final CustomerView view;
    private final CustomerModel model;

    //== CONSTRUCTOR ==//
    public CustomerController(User user, CustomerView view, CustomerModel model) {
        this.user = user;
        this.view = view;
        this.model = model;
    }

    //== CUSTOMER START ==//
    public void start() {

        view.displayWelcome(user.getUsername());

        // Display customer menu
        view.displayMessage("1. View Rooms");
        view.displayMessage("2. Make Reservation");
        view.displayMessage("3. Manage Reservations");
        view.displayMessage("4. Sign Waiver");
        view.displayMessage("5. View Profile");
        view.displayMessage("6. Logout");

        // Get Response
        int selection = view.getSelection();

        // Handle Selection
        switch (selection) {

            case 1:
                //viewRooms();
                break;

            case 2:
                //makeReservation();
                break;

            case 3:
                //manageReservations();
                break;

            case 4:
                //signWaiver();
                break;

            case 5:
                //viewProfile();
                break;

            case 6:
                //logout();
                return;

            default:
                view.displayError("Invalid selection. Please try again.");
                break;
        }

        start();
    }
}