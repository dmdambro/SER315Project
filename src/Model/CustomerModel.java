package Model;

import Model.Leaderboard;
import Model.Reservations.BookReservation;
import Model.Reservations.Reservation;
import Model.Reservations.ReservationSchedule;
import Model.Reservations.Status;
import Model.Rooms.Hint;
import Model.Rooms.Puzzle;
import Model.Rooms.Room;
import Model.Rooms.RoomManager;
import Model.Session.ActiveSession;
import Model.Session.SessionPlayer;
import Model.Session.Statistic;
import Model.Users.Customer;
import Model.Users.Team;
import Model.Users.User;
import Model.Users.UserManager;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


public class CustomerModel {
    private final BookReservation reservationBooker;
    private final ReservationSchedule reservationSchedule;
    private final RoomManager roomManager;
    private final UserManager userManager;
    private final SessionPlayer userSession;



    public CustomerModel(BookReservation booker, ReservationSchedule schedule, RoomManager rooms, UserManager users, SessionPlayer userSession) {
        reservationBooker = booker;
        reservationSchedule = schedule;
        roomManager = rooms;
        userManager = users;
        this.userSession = userSession;
    }

    public User register()
    {
        return null;
    }

    public Reservation createReservation(Team team, Room room, LocalDateTime time)
    {
        return reservationBooker.create(team, room, time); // null if not available
    }

    public void updateReservation(Reservation reservation)
    {
        return;
    }

    public void cancelReservation(Reservation reservation)
    {
        return;
    }

    public List<Room> getRooms()
    {
        return roomManager.getRooms();
    }

    public Room getRoom(int roomID)
    {
        return roomManager.getRoom(roomID);
    }

    public List<LocalDateTime> getAvailableReservations(Room room)
    {
        return reservationSchedule.getAvailableReservations(room);
    }

    public Team createSoloTeam(Customer customer)
    {
        return new Team(customer.getUsername() + "'s Team", List.of(customer));
    }

    public Team createTeam(String name,List<Customer> members)
    {
        return new Team(name, members);
    }

    public Customer createGuestCustomer(String name,LocalDate birthdate)
    {
        userManager.addCustomer(name, "temp", birthdate);
        return userManager.findCustomer(name);
    }

    public boolean checkCapacity(Room room, int numPlayers)
    {
        return reservationSchedule.checkCapacity(room, numPlayers);
    }

    public void signWaiver(Customer customer)
    {
        return;
    }

    public Puzzle getPuzzle()
    {
        return null; 
    }

    public boolean checkAnswer(ActiveSession session, String answer)
    {
        session.setStatus("IN_PROGRESS");
        return userSession.checkAnswer(answer, session);
    }

    public Hint getHint(int sessionID)
    {
        return null;
    }

    public Leaderboard getLeaderboard()
    {
        return null;
    }

    public ActiveSession getActiveSession(Customer customer) {
        return userSession.getCustomerSession(customer);
    }

    public Statistic endSession(ActiveSession session) {
        session.setStatus("Finished");
        session.getReservation().setStatus(Status.COMPLETED);
        return userSession.endSession(session);
    }
}
