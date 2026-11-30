package Model.Session.Observer;

import Model.Session.ActiveSession;

public interface SessionObserver {
    void update(ActiveSession session);
}
