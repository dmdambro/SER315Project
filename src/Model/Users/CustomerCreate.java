package Model.Users;

import java.time.LocalDate;

public interface CustomerCreate {
    void addCustomer(String username, String password, LocalDate birthdate);

    Customer findCustomer(String username);
}
