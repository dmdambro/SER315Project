package Model;

//== IMPORTS ==//

import Model.Reservations.ReservationManager;
import Model.Rooms.*;
import java.util.List;

public class AdminModel {
    //== AUTHENTICATION ==//
    RoomManager roomManager;
    ReservationManager reservationManager;


    public AdminModel(RoomManager roomManager, ReservationManager reservationManager) {
        this.roomManager = roomManager;
        this.reservationManager = reservationManager;
    }

    public void logout() {

    }


    //== HINT MANAGEMENT ==//

    public void addHint() {

    }

    public void removeHint() {

    }


    //== PUZZLE MANAGEMENT ==//

    public void addPuzzle() {
        
    }

    public void removePuzzle() {

    }


    //== ROOM MANAGEMENT ==//

    public void manageRooms() {

    }


    //== LEADERBOARD MANAGEMENT ==//

    public void manageLeaderboard() {

    }


    //== RESERVATION MANAGEMENT ==//

    public void manageReservations() {

    }

    public List<Room> getRooms() {
        return List.copyOf(roomManager.getRooms());
    }

    public Room getRoom(int roomID) {
        for (Room room : roomManager.getRooms()) {
            if (room.getRoomId() == roomID) {
                return room;
            }
        }
        return null;
    }
}