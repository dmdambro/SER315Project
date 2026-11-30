package Model.Reservations;

import Model.Rooms.Room;
import Model.Users.Team;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class ReservationManager implements BookReservation, ReservationSchedule{

    //== ATTRIBUTES ==//
    // time slots per room, available times computed based on day and time
    private static final LocalTime[] TIME_SLOTS = {LocalTime.of(13, 0), LocalTime.of(15, 0), LocalTime.of(17, 0), LocalTime.of(19, 0)};
    private Map<Room, List<Reservation>> reservedReservations;
    private int idCounter;

    //== CONSTRUCTOR ==//
    public ReservationManager() {
        reservedReservations = new HashMap<>();
        idCounter = 0;
    }

    @Override
    public Reservation create(Team team, Room room, LocalDateTime time) {
        if (!isTimeAvailable(room, time)) {
            return null;
        }
        idCounter++;
        Reservation reservation = new Reservation(idCounter, time, room, team);
        getReservations(room).add(reservation);
        return reservation;
    }

    @Override
    public void update(Reservation reservation) {
        // future implementation
    }

    @Override
    public void cancel(Reservation reservation) {
        reservation.setStatus(Status.CANCELLED);
    }

    @Override
    public List<Reservation> getRoomSchedule(Room room) {
        List<Reservation> reservations = new ArrayList<>();
        for (Reservation reservation : getReservations(room)) {
            if (reservation.getStatus() != Status.CANCELLED) {
                reservations.add(reservation);
            }
        }
        return reservations;
    }

    @Override
    public List<Reservation> getTodayReservations() {
        List<Reservation> reservations = new ArrayList<>();
        for (List<Reservation> list : reservedReservations.values()) {
            for (Reservation reservation : list) {
                // add if reservation is reserved and for today
                if (reservation.getStatus() == Status.RESERVED && reservation.getDateTime().toLocalDate().equals(LocalDate.now())) {
                    reservations.add(reservation);
                }
            }
        }
        return reservations;
    }

    @Override
    public List<LocalDateTime> getAvailableReservations(Room room) {
        //TODO Implement
        return null;
    }

    private List<Reservation> getReservations(Room room) {
        return reservedReservations.computeIfAbsent(room, key -> new ArrayList<>());
    }

    private boolean isTimeAvailable(Room room, LocalDateTime time) {
        //TODO implement
        return false;
    }

    @Override
    public boolean checkWaiversSigned(Reservation reservation) {
        return reservation.getTeam().checkTeamWaivers(reservation.getRoom().getRoomId()) || !reservation.getRoom().requiresWaiver();
    }

    @Override
    public boolean checkAges(Reservation reservation) {
        return reservation.getTeam().checkMembersAge(reservation.getRoom().getAgeLimit());
    }

    @Override
    public boolean checkCapacity(Reservation reservation) {
        return reservation.getRoom().getMaxPlayers() >= reservation.getTeam().getTeamSize();
    }

}
