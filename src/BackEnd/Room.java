/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;

/**
 *
 * @author Anuradha
 */
public class Room {
    private int roomId;
    private String roomNumber;
    private String roomType;      // e.g., SINGLE, DOUBLE, DELUXE, SUITE
    private double pricePerNight;
    private String status;        // e.g., AVAILABLE, OCCUPIED, DIRTY, MAINTENANCE

    // Default constructor
    public Room() {
        this.status = "AVAILABLE";
    }

    // Parameterized constructor
    public Room(int roomId, String roomNumber, String roomType, double pricePerNight, String status) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.status = status;
    }

    // Calculates stay cost for a given number of nights
    public double calculateStayCost(int nights) {
        if (nights <= 0) {
            return 0.0;
        }
        return this.pricePerNight * nights;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        if (roomNumber != null) {
            this.roomNumber = roomNumber.trim().toUpperCase();
        }
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        if (roomType != null) {
            this.roomType = roomType.trim().toUpperCase();
        }
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight >= 0) {
            this.pricePerNight = pricePerNight;
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status != null) {
            this.status = status.trim().toUpperCase();
        }
    }
    
}
