package Controller;

import Model.CustomerModel;
import Model.Reservations.Reservation;
import Model.Rooms.Room;
import Model.Session.ActiveSession;
import Model.Session.Statistic;
import Model.Users.Customer;
import Model.Users.Team;
import Model.Users.User;
import View.CustomerView;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
        view.displayMessage("5. Join Session");
        view.displayMessage("6. Logout");

        // Get Response
        int selection = view.getSelection();

        // Handle Selection
        switch (selection) {

            case 1:
                //viewRooms();
                break;

            case 2:
                makeReservation();
                break;

            case 3:
                //manageReservations();
                break;

            case 4:
                //signWaiver();
                break;

            case 5:
                joinSession();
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

    //== MAKE RESERVATION --> MAIN WORKFLOW ==//
    public void makeReservation()
    {
        /*
            [v] show list of rooms
            [v] prompt user for room and get selected room 
            [v] show details of selected room
            [v] ask user if they will be in a team (yes, no) and get input
            yes -> [v] get team name, number of members, and details for each team member
                -> [m] create customer objects and team object with size equal to number of members
            no -> [m] create customer object for lone customer
            [m] check if members <= max room capacity
            yes -> [v] display available dates and times for selected room
                -> [v] prompt user for selected date/time and get input
                -> [v] prompt user to confirm reservation (yes, no)
                yes -> [m] check if date and time are available (yes, no)
                    yes -> [m] save reservation
                        -> [v] display confirmation to user 
                        -> END
                    no -> [v] display time unavailable error
                       -> [v] display available dates and times for selected room
                no -> [v] display reservation not created
                   -> END
            no -> [v] display capacity error
               -> [v] reprompt for team details
        */
       // Outer Loop = Room Change target (back to select room)
        while (true) {
            view.displayMessage("--- Make Reservation ---");
            view.displayRooms(model.getRooms());

            // SELECT ROOM
            int roomID = view.getRoomId();
            Room room = model.getRoom(roomID);
            while (room == null) {
                view.displayError("Room not found. Please try again.\n");
                roomID = view.getRoomId();
                room = model.getRoom(roomID);
            } 

            // DISPLAY SELECTED ROOM DETAILS
            view.displayRoomDetails(room);

            // Form Exit / Room Change checkpoint (after room selected)
            int step = view.getReservationStepChoice();
            switch (step) {
                case 1: // Continue to next step
                    break;
                case 2: // Change Room -> Clear and Reselect Room
                    continue;
                case 3: // Form Exit
                    view.displayMessage("Reservation not created.\n");
                    return;
                default: // shouldn't happen but safe to have
                    view.displayError("Unknown Error Making Reservation.");
                    return;
            }

            // Build Team (One or More Members)
            Team team;
            boolean isTeam = view.askYesNo("Are you booking as a team?");
            if (isTeam) {
                team = buildTeam(room);
            }
            else {
                team = model.createSoloTeam((Customer) user);
            }

            // Form Exit / Room Change checkpoint (after team is assembled)
            step = view.getReservationStepChoice();
            switch (step) {
                case 1: // Continue to next step
                    break;
                case 2: // Change Room -> Clear and Reselect Room
                    continue;
                case 3: // Form Exit
                    view.displayMessage("Reservation not created.\n");
                    return;
                default: // shouldn't happen but safe to have
                    view.displayError("Unknown Error Making Reservation.");
                    return;
            }

            // --- Date/time + confirm loop ---
            while (true) {
                // Display Available room times and
                List<LocalDateTime> slots = model.getAvailableReservations(room);
                view.displayAvailableTimes(slots);
                if (slots == null || slots.isEmpty()) {
                    // offer leave or change room
                    step = view.getReservationNoTimeChoice();
                    if (step == 1) { // Change room -> reselect room
                        break;
                    } else if (step == 2) { // Cancel reservation
                        view.displayMessage("Reservation not created.\n");
                        return;
                    }
                }

                int timeIndex = view.getTimeSelection(slots.size());
                while (timeIndex < 1 || timeIndex > slots.size()) {
                    view.displayError("Invalid selection. Please try again.\n");
                    timeIndex = view.getTimeSelection(slots.size());
                }
                LocalDateTime chosen = slots.get(timeIndex - 1);
                // Form Exit / Room Change checkpoint (before confirm)
                step = view.getReservationStepChoice();
                if (step == 3) {
                    view.displayMessage("Reservation not created.\n");
                    return;
                }
                if (step == 2) {
                    break; // clear and go back to room select
                }
                // Confirm reservation (yes/no) — "no" is also Form Exit path
                if (!view.askYesNo("Confirm this reservation?")) {
                    view.displayMessage("Reservation not created.\n");
                    return;
                }
                Reservation reservation = model.createReservation(team, room, chosen);
                if (reservation != null) {
                    view.displayReservationConfirmation(reservation);
                    return; // success end
                }
                view.displayError("Selected time is unavailable.\n");
                // loop → display available dates/times again
            }
            // broke out of time loop because of Room Change
        }
    }

    // makeReservation HELPER FOR TEAM CREATION
    private Team buildTeam(Room room) {
        String teamName = view.getTeamName();
        int teamSize = view.getTeamSize();
        while (!model.checkCapacity(room, teamSize)) {
            view.displayError("Team size exceeds room capacity. Please try again.\n");
            teamSize = view.getTeamSize();
        }
        List<Customer> members = new ArrayList<>();
        for (int i = 0; i < teamSize; i++) {
            String memberName = view.getMemberName(i + 1);
            LocalDate birthdate = view.getMemberBirthdate(i + 1);
            Customer member = model.createGuestCustomer(memberName, birthdate);
            members.add(member);
        }
        return model.createTeam(teamName, members);
    }

    public void joinSession() {
        ActiveSession session = model.getActiveSession((Customer) user);
        if (session == null) {
            view.displayMessage("You do not have any active sessions.\n");
            return;
        }
        view.displayMessage("Joining session...\n");

        while (true) {
            if (session.isComplete()) {
                view.displayMessage("Session finished.\n");
                Statistic stat = model.endSession(session);
                view.displayStatistics(stat);
                return;
            }

            view.displayPuzzle(session);
            String answer = view.getPlayerAnswer();
            boolean correct = model.checkAnswer(session, answer);
            if (correct) {
                view.displayMessage("Correct!\n");
            } else {
                view.displayMessage("Incorrect.\n");
            }
        }
    }
}