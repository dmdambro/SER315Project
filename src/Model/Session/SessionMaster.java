package Model.Session;

import Model.Reservations.Reservation;

import java.util.List;

public interface SessionMaster {
    ActiveSession start(Reservation reservation);

    Statistic endSession(ActiveSession session);

    ActiveSession getSession(int sessionID);

    List<ActiveSession> getActiveSessions();

    void updateStatus(String status, ActiveSession session);

    void recordPuzzleProgress(ActiveSession session);

    void giveHint(ActiveSession session, String hint);

}
