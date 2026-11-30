package Model.Reservations;

import Model.Rooms.Room;
import Model.Users.Team;

import java.time.LocalDateTime;

public interface BookReservation {
    public Reservation create(Team team, Room room, LocalDateTime time);

    public void update(Reservation reservation);

    public void cancel(Reservation reservation);
}
