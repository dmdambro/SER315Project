package Model.Rooms;

//== IMPORTS ==//
import java.util.ArrayList;
import java.util.List;


public class RoomManager {

    //== ATTRIBUTES ==//
    ArrayList<Room> rooms = new ArrayList<Room>();

    //== CONSTRUCTOR ==//
    //Default Constructor

    //== GETTERS ==//
    public List<Room> getRooms() {
        return this.rooms;
    }

    public Room getRoom(int roomId) {
        for (Room room : rooms) {
            if (room.getRoomId() == roomId) {
                return room;
            }
        }
        return null;
    }

    //== METHODS ==//
    public void addRoom(int roomId, String theme, int timeLimitMinutes, int difficulty,
                        int maxPlayers, int ageLimit, List<Puzzle> puzzles) {
        rooms.add(new Room(roomId, theme, timeLimitMinutes, difficulty, maxPlayers, ageLimit, puzzles));
    }

    public boolean removeRoom(int roomId) {
        return rooms.remove(getRoom(roomId));
    }
}
