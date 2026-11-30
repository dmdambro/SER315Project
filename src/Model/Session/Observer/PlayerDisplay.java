package Model.Session.Observer;

import Model.Session.ActiveSession;

public class PlayerDisplay implements SessionObserver {

    @Override
    public void update(ActiveSession session) {

        // should be in view?
        System.out.println("[Player] Session #" + session.getSessionId() + " | " + session.getSessionProgress());
    }
}
