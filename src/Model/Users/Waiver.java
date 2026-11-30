package Model.Users;


public class Waiver {

    //== ATTRIBUTES ==//
    private final int RoomWaiverID;
    // changed to point to a specific room, so when starting a reservation, the waiver can be linked to the room in some way

    //== CONSTRUCTOR ==//
    public Waiver(int waiverID) {
        this.RoomWaiverID = waiverID;
    }

    //== GETTERS ==//
    public int getRoomWaiverID() {
        return RoomWaiverID;
    }
}
