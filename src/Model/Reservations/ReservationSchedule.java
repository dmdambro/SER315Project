package Model.Reservations;

import Model.Rooms.Room;
import java.time.LocalDateTime;
import java.util.List;

public interface ReservationSchedule {
    public List<Reservation> getRoomSchedule(Room room);

    public boolean checkWaiversSigned(Reservation reservation);

    public boolean checkAges(Reservation reservation);

    public boolean checkCapacity(Room room, int numPlayers);

    public List<Reservation> getTodayReservations();

    public List<LocalDateTime> getAvailableReservations(Room room);
}
