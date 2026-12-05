//== IMPORTS ==//
import Controller.AdminController;
import Controller.CustomerController;
import Controller.GameMasterController;
import Model.AdminModel;
import Model.CustomerModel;
import Model.GameMasterModel;
import Model.Leaderboard;
import Model.Reservations.ReservationManager;
import Model.Rooms.Hint;
import Model.Rooms.Puzzle;
import Model.Rooms.RoomManager;
import Model.Session.SessionManager;
import Model.Users.*;
import View.AdminView;
import View.CustomerView;
import View.GameMasterView;
import java.time.LocalDate;
import java.util.Scanner;

public User user = null;

void main() {

    //== INITIALIZATION START ==//
    Scanner scnr = new Scanner(System.in);
    UserManager users = new UserManager();
    RoomManager rooms = new RoomManager();
    ReservationManager reservationManager = new ReservationManager();
    Leaderboard leaderboard = new Leaderboard();
    SessionManager userSession = new SessionManager(leaderboard);
    // attach observers
    AdminView adminView = new AdminView(scnr);
    CustomerView customerView = new CustomerView(scnr);
    GameMasterView gameMasterView = new GameMasterView(scnr);
    userSession.attach(customerView);
    userSession.attach(gameMasterView);
    AdminModel adminModel = new AdminModel(rooms, reservationManager);
    CustomerModel customerModel = new CustomerModel(reservationManager, reservationManager, rooms, users, userSession);
    GameMasterModel gameMasterModel = new GameMasterModel(reservationManager, userSession);

    // Create users
    users.addAdmin("admin01", "admin");
    users.addGameMaster("GM01", "GM");
    users.addCustomer("Rocky Perez", "abc123", LocalDate.of(1972, 11, 14));

    // Create Room
    List<Hint> r1P1Hints = new ArrayList<>(); // reuse for testing purposes
    r1P1Hints.add(new Hint("Really?", 1));
    r1P1Hints.add(new Hint("Disappointing.", 2));

    List<Puzzle> room1Puzzles = new ArrayList<>();
    room1Puzzles.add(new Puzzle(1,
            "2+2?",
            "4",
            1,
            20,
            r1P1Hints
            ));
    room1Puzzles.add(new Puzzle(2,
            "8+9",
            "17",
            1,
            20,
            r1P1Hints
            ));
    room1Puzzles.add(new Puzzle(3,
            "6*9",
            "54",
            2,
            40,
            r1P1Hints
            ));
    rooms.addRoom(1, "Math :o", 90,1, 8, 18, room1Puzzles);

    int login = 0;
    //== INITIALIZATION END ==//

    System.out.println("\n====== WELCOME TO <INSERT NAME HERE> =======");

    while (login == 0) {
        //== INPUT GATHERING ==//
        String usernameInput = getUsername(scnr);
        if (usernameInput.equalsIgnoreCase("exit")) {
          break;
        }
        String passwordInput = getPassword(scnr);

        //== ATTEMPT LOGIN ==//
        login = login(users, usernameInput, passwordInput);

        switch (login) {

            case 1:
                // ADMIN ACCESS
                AdminController adminController = new AdminController(user, adminView, adminModel);

                adminController.start();
                login = 0; //reset back to default
                break;

            case 2:
                // CUSTOMER ACCESS
                CustomerController customerController = new CustomerController(user, customerView, customerModel);

                customerController.start();
                login = 0; //reset back to default
                break;

            case 3:
                GameMasterController gameMasterController = new GameMasterController(user, gameMasterView, gameMasterModel);

                gameMasterController.start();
                login = 0; //reset back to default
                break;

            case 0:
                // FAILED LOGIN
                System.out.println("\n" + "\u001B[41m" + "Invalid username or password." + "\u001B[0m");
                continue;
            default:
                System.out.println("Unknown Error.");
                return;
        }
        System.out.println("Logging out...\n");
    }

    //== BREAKDOWN ==//
    scnr.close();
}

public String getUsername(Scanner scnr) {
    System.out.print("\nEnter username (\"Exit\" to exit): ");
    return scnr.nextLine();
}

public String getPassword(Scanner scnr) {
    System.out.print("Enter password: ");
    return scnr.nextLine();
}

// Uses a String to choose which authorization user has.
// We don't have a list of users, therefore I check through all databases via UserManager
// int login represents {failed, Admin, Customer, GameMaster} 0-3
public int login(UserManager users, String usernameInput, String passwordInput) {
    int login = 0;

    for (Admin admin : users.getAdmins()) {
        if (admin.getUsername().equals(usernameInput)) {
            if (admin.getPassword().equals(passwordInput)) {
                login = 1;
                user = admin;
            }
        }
    }

    for (Customer customer : users.getCustomers()) {
        if (customer.getUsername().equals(usernameInput)) {
            if (customer.getPassword().equals(passwordInput)) {
                login = 2;
                user = customer;
            }
        }
    }

    for (GameMaster gameMaster : users.getGameMasters()) {
        if (gameMaster.getUsername().equals(usernameInput)) {
            if (gameMaster.getPassword().equals(passwordInput)) {
                login = 3;
                user = gameMaster;
            }
        }
    }

    return login;
}