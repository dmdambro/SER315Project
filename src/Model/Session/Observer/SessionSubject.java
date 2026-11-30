package Model.Session.Observer;

import Model.Session.ActiveSession;

public interface SessionSubject {
    public void attach(SessionObserver observer);

    public void detach(SessionObserver observer);

    public void notifyObservers(ActiveSession session);
}
