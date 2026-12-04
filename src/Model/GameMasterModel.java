package Model;

import Model.Reservations.Reservation;
import Model.Reservations.ReservationSchedule;
import Model.Session.ActiveSession;
import Model.Session.SessionMaster;

import java.util.List;

public class GameMasterModel {
    private ReservationSchedule reservationSchedule;
    private SessionMaster sessionMaster;

    public GameMasterModel(ReservationSchedule reservationSchedule, SessionMaster sessionMaster) {
        this.reservationSchedule = reservationSchedule;
        this.sessionMaster = sessionMaster;
    }

    public List<ActiveSession> getActiveSessions() {
        return sessionMaster.getActiveSessions();
    }

    public ActiveSession startSession(Reservation reservation) {
        return sessionMaster.start(reservation);
    }

    public List<Reservation> getTodayReservations() {
        return reservationSchedule.getTodayReservations();
    }
}
