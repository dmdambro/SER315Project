package Model.Users;

public abstract class User {

    //== ATTRIBUTES ==//
    protected String username;
    protected String password;

    //== CONSTRUCTOR ==//
    public User(String username, String password) {

        this.username = username;
        this.password = password;
    }

    //== GETTERS ==//
    public String getUsername() { return this.username; }

    public String getPassword() { return this.password; }

    //== METHODS ==//
    public void changePassword(String oldPassword, String newPassword) {

        if (oldPassword.equals(this.password)) {
            this.password = newPassword;
        }
    }
}
