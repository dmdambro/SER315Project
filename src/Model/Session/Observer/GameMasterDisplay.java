package Model.Session.Observer;

import Model.Session.ActiveSession;

public class GameMasterDisplay implements SessionObserver {

    @Override
    public void update(ActiveSession session) {
        String puzzle = session.isComplete() ? "done" : session.getPuzzleNumber() + "/" + session.getTotalPuzzles();

        // super basic let the gm know a change happened in session # x
        // should be in view?
        System.out.println("[GM] Session #" + session.getSessionId());
    }
}
