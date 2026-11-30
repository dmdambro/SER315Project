package Model.Users;

//== IMPORTS ==//
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UserManager implements CustomerCreate {

    //== ATTRIBUTES ==//
    List<Admin> admins = new ArrayList<Admin>();
    List<Customer> customers = new ArrayList<Customer>();
    List<GameMaster> gameMasters = new ArrayList<GameMaster>();

    //== CONSTRUCTOR ==//
    // Default Constructor

    //== GETTERS ==//
    public List<Admin> getAdmins() {
        return admins;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<GameMaster> getGameMasters() {
        return gameMasters;
    }

    //== METHODS ==//
    public void addAdmin(String username, String password) {
        admins.add(new Admin(username, password));
    }

    public void addCustomer(String username, String password, LocalDate birthdate) {
        customers.add(new Customer(username, password, birthdate));
    }

    public void addGameMaster(String username, String password) {
        gameMasters.add(new GameMaster(username, password));
    }

    public Customer findCustomer(String username) {
        for (Customer customer : customers) {
            if (customer.getUsername().equals(username)) {
                return customer;
            }
        }
        return null;
    }
}
