package Model.Users;

//== IMPORTS ==//
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Customer extends User {

    //== ATTRIBUTES ==//
    private final LocalDate birthdate;
    private List<Waiver> signedWaivers = new ArrayList<Waiver>();


    //== CONSTRUCTOR ==//
    public Customer(String username, String password, LocalDate birthdate) {
        super(username, password);
        this.birthdate = birthdate;
    }

    //== METHODS ==//

    public void signWaiver(Waiver waiver) {
        signedWaivers.add(waiver);
    }

    public boolean hasSignedWaiver(int roomID) {
        for (Waiver signed : this.signedWaivers) {
            if (signed.getRoomWaiverID() == roomID) {
                return true;
            }
        }
        return false;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public int getAge() {
        return (LocalDate.now().getYear() - birthdate.getYear());
    }

}
