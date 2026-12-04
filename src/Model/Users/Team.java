package Model.Users;

import java.time.LocalDate;
import java.util.List;

public class Team {
    private int teamID;
    private String teamName;
    private List<Customer> teamMembers;
    private static int nextID = 1;

    public Team(String teamName, List<Customer> teamMembers) {
        this.teamID = nextID++;
        this.teamName = teamName;
        this.teamMembers = teamMembers;
    }

    public boolean checkTeamWaivers(int roomID) {
        for (Customer customer : teamMembers) {
            if (!customer.hasSignedWaiver(roomID)) {
                return false;
            }
        }
        return true;
    }

    public boolean checkMembersAge(int ageLimit) {
        for (Customer customer : teamMembers) {
            if (customer.getAge() < ageLimit) { // doesn't take into accoutn months
                return false;
            }
        }
        return true;
    }

    public boolean hasMember(Customer customer) {
        return teamMembers.contains(customer);
    }

    public int getTeamID() {
        return teamID;
    }
    public String getTeamName() {
        return teamName;
    }
    public int getTeamSize() {
        return teamMembers.size();
    }
    public List<Customer> getTeamMembers() {
        return List.copyOf(teamMembers);
    }

    @Override
    public String toString() {
        return teamName;
    }
}
