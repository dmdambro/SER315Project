package Model.Reservations;

//== IMPORTS ==//
import Model.Rooms.Room;
import Model.Users.Team;
import java.time.LocalDateTime;

public class Reservation {

    //== ATTRIBUTES ==//
    private final int reservationID;
    private final LocalDateTime dateTime;
    private final Room room;
    private Status status;
    private Team team;

    //== CONSTRUCTOR ==//
    public Reservation(int reservationID, LocalDateTime dateTime, Room room, Team team) {
        this.reservationID = reservationID;
        this.dateTime = dateTime;
        this.room = room;
        this.status = Status.OPEN;
        this.team = team;
    }

    //== GETTERS ==//
    public int getReservationID() { return this.reservationID; }
    public LocalDateTime getDateTime() { return this.dateTime; }
    public Room getRoom() { return this.room; }
    public Status getStatus() { return this.status; }
    public Team getTeam() { return this.team; }


    //== METHODS ==//
    public void setStatus(Status status) {
        this.status = status;
    }

}
