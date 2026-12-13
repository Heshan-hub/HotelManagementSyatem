/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 *
 * @author Anuradha
 */
public class RoomDAO {
    private static final Map<String, Room> roomMap = new HashMap<>();
    private static int nextRoomId = 1;

    static {
        // Sample rooms for quick testing
        addInitialRoom(new Room(nextRoomId++, "101", "SINGLE", 8000.0, "AVAILABLE"));
        addInitialRoom(new Room(nextRoomId++, "102", "DOUBLE", 12000.0, "AVAILABLE"));
        addInitialRoom(new SuiteRoom(nextRoomId++, "201", 25000.0, "AVAILABLE", 0.10));
    }

    private static void addInitialRoom(Room room) {
        roomMap.put(room.getRoomNumber(), room);
    }

    // Add a new room (checks duplicate room number)
    public Room addRoom(Room room) throws InvalidInputException, DuplicateRecordException {
        if (room == null || room.getRoomNumber() == null || room.getRoomNumber().isEmpty()) {
            throw new InvalidInputException("Room number is required.");
        }
        if (room.getPricePerNight() <= 0) {
            throw new InvalidInputException("Room price must be greater than zero.");
        }
        if (roomMap.containsKey(room.getRoomNumber())) {
            throw new DuplicateRecordException("Room " + room.getRoomNumber() + " already exists.");
        }

        room.setRoomId(nextRoomId++);
        roomMap.put(room.getRoomNumber(), room);
        return room;
    }

    // Update room status (AVAILABLE, OCCUPIED, DIRTY)
    public void updateRoomStatus(int roomId, String newStatus) throws InvalidInputException {
        if (newStatus == null || newStatus.trim().isEmpty()) {
            throw new InvalidInputException("Room status cannot be empty.");
        }
        Room room = findById(roomId);
        if (room == null) {
            throw new InvalidInputException("Room not found.");
        }
        room.setStatus(newStatus);
    }

    // Find by Room Number (Overloaded search #1)
    public Room searchRoom(String roomNumber) {
        if (roomNumber == null) return null;
        return roomMap.get(roomNumber.trim().toUpperCase());
    }

    // Filter by Type & Status (Overloaded search #2)
    public List<Room> searchRoom(String roomType, String status) {
        List<Room> result = new ArrayList<>();
        for (Room r : roomMap.values()) {
            boolean typeMatch = (roomType == null || roomType.isEmpty() || r.getRoomType().equalsIgnoreCase(roomType));
            boolean statusMatch = (status == null || status.isEmpty() || r.getStatus().equalsIgnoreCase(status));
            if (typeMatch && statusMatch) {
                result.add(r);
            }
        }
        return result;
    }

    public Room findById(int roomId) {
        for (Room r : roomMap.values()) {
            if (r.getRoomId() == roomId) {
                return r;
            }
        }
        return null;
    }

    public List<Room> getAllRooms() {
        return new ArrayList<>(roomMap.values());
    }
    
}
