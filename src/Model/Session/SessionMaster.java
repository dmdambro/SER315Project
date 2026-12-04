package Model.Session;

import Model.Reservations.Reservation;

import java.util.List;

public interface SessionMaster {
    public ActiveSession start(Reservation reservation);

    public Statistic endSession(ActiveSession session);

    public ActiveSession getSession(int sessionID);

    public List<ActiveSession> getActiveSessions();

    public void updateStatus(String status, ActiveSession session);

    public void recordPuzzleProgress(ActiveSession session);

    public void giveHint(ActiveSession session, String hint);

}
