
package Model.Session;

//== IMPORTS ==//
import Model.Leaderboard;
import Model.Reservations.Reservation;
import Model.Reservations.Status;
import Model.Rooms.Hint;
import Model.Rooms.Puzzle;
import Model.Session.Observer.SessionObserver;
import Model.Session.Observer.SessionSubject;
import Model.Users.Customer;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SessionManager implements SessionSubject, SessionMaster, SessionPlayer {

    //== ATTRIBUTES ==//
    private List<ActiveSession> activeSessions = new ArrayList<>();
    private List<SessionObserver> observers = new ArrayList<>();
    private final Leaderboard leaderboard;
    private int nextSessionID = 1;

    public SessionManager(Leaderboard leaderboard) {
        this.leaderboard = leaderboard;
    }

    //== OBSERVER METHODS ==//

    public void attach(SessionObserver observer) {
        observers.add(observer);
    }

    public void detach(SessionObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(ActiveSession session) {
        for (SessionObserver observer : observers) {
            observer.update(session);
        }
    }

    //== SESSION METHODS ==//

    public ActiveSession start(Reservation reservation) {
        ActiveSession session = new ActiveSession(nextSessionID++, reservation);
        reservation.setStatus(Status.IN_PROGRESS);
        activeSessions.add(session);
        notifyObservers(session);
        return session;
    }

    public Statistic endSession(ActiveSession session) {
        boolean roomCompleted = session.isComplete();
        session.setEndTime(LocalDateTime.now());
        Statistic statistic = new Statistic(
                session.getSessionId(),
                session.getTotalTime(),
                roomCompleted,
                session.getNumHintsUsed(),
                session.getFailedAttempts(),
                session.getTotalAttempts(),
                session.getCompletedPuzzles(),
                session.getRoom().getDifficulty(),
                session.getBaseScore()
        );

        statistic.setFinalScore(session.getRoom().calculateScore(statistic));

        // update session info
        session.setStatus(roomCompleted ? "Completed" : "Failed");
        session.setSessionProgress(roomCompleted ? "Escaped" : "Session over");
        session.getReservation().setStatus(Status.COMPLETED);

        activeSessions.remove(session);
        // leaderboard also updates
        // ...

        notifyObservers(session);
        return statistic;
    }

    public ActiveSession getSession(int sessionID) {
        for (ActiveSession session : activeSessions) {
            if (session.getSessionId() == sessionID) {
                return session;
            }
        }
        return null;
    }

    public List<ActiveSession> getActiveSessions() {
        return activeSessions;
    }

    public void updateStatus(String status, ActiveSession session) {
        session.setStatus(status);
        session.setSessionProgress("Status updated to " + status);
        notifyObservers(session);
    }

    // gm skips current puzzle
    public void recordPuzzleProgress(ActiveSession session) {
        int skipped = session.getPuzzleNumber();
        session.completePuzzle(0);
        if (session.isComplete()) {
            endSession(session);
            return;
        }
        session.setSessionProgress("Game Master skipped puzzle " + skipped);
        notifyObservers(session);
    }

    @Override
    public void giveHint(ActiveSession session, String hint) {
        session.setSessionProgress("GM Hint");
        session.setLastGMHint(hint);
        notifyObservers(session);
    }

    public ActiveSession getCustomerSession(Customer customer) {
        for (ActiveSession session : activeSessions) {
            if (session.getReservation().getTeam().hasMember(customer)) {
                return session;
            }
        }
        return null;
    }

    //== PUZZLE METHODS ==//

    public boolean checkAnswer(String answer, ActiveSession session) {
        if (!session.getStatus().equals("IN_PROGRESS")) {
            return false;
        }

        Puzzle puzzle = session.getCurrentPuzzle();
        boolean isCorrect = puzzle.isCorrectAnswer(answer);
        session.attempt(isCorrect);

        if (isCorrect) {
            int puzzleNum = session.getPuzzleNumber();
            session.completePuzzle(puzzle.getPointValue());

            if (session.isComplete()) {
                endSession(session);
                session.setSessionProgress("Room Complete.");
                notifyObservers(session);
                return true;
            }

            session.setSessionProgress("Puzzle " + puzzleNum + " complete");
        } else {
            session.setSessionProgress("Incorrect answer for puzzle" + session.getPuzzleNumber());
        }
        notifyObservers(session);
        return isCorrect;
    }

    public Hint getHint(ActiveSession session) {
        if (!session.getStatus().equals("IN_PROGRESS")) {
            return null;
        }

        Hint hint = session.getCurrentPuzzle().getHint(session.getCurrHintIndex());
        if (hint == null) return null;

        session.useHint();
        session.setSessionProgress("Hint used");
        notifyObservers(session);
        return hint;
    }

}
