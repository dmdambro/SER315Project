package Model.Session;

import Model.Rooms.Hint;
import Model.Users.Customer;

public interface SessionPlayer {
    public boolean checkAnswer(String answer, ActiveSession session);

    public Hint getHint(ActiveSession session);

    public ActiveSession getCustomerSession(Customer customer);

    public Statistic endSession(ActiveSession session);

}
