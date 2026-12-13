/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author Anuradha
 */
public class Booking implements Billable {
    private int bookingId;
    private int guestId;
    private int roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double roomRatePerNight;
    private double extraCharges;
    private String status; // e.g., PENDING, CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED

    // Default constructor
    public Booking() {
        this.status = "PENDING";
    }

    // Parameterized constructor
    public Booking(int bookingId, int guestId, int roomId, LocalDate checkInDate,
                   LocalDate checkOutDate, double roomRatePerNight, double extraCharges, String status) {
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        if (roomRatePerNight >= 0) {
            this.roomRatePerNight = roomRatePerNight;
        }
        if (extraCharges >= 0) {
            this.extraCharges = extraCharges;
        }
        if (status != null && !status.trim().isEmpty()) {
            this.status = status.trim().toUpperCase();
        } else {
            this.status = "PENDING";
        }
    }

    // Calculates number of nights between check-in and check-out
    public long getNights() {
        if (checkInDate == null || checkOutDate == null) {
            return 0;
        }
        long nights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        return Math.max(0, nights);
    }

    // Implements Billable interface
    @Override
    public double calculateBill() {
        long nights = getNights();
        return (nights * roomRatePerNight) + extraCharges;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public double getRoomRatePerNight() {
        return roomRatePerNight;
    }

    public void setRoomRatePerNight(double roomRatePerNight) {
        if (roomRatePerNight >= 0) {
            this.roomRatePerNight = roomRatePerNight;
        }
    }

    public double getExtraCharges() {
        return extraCharges;
    }

    public void setExtraCharges(double extraCharges) {
        if (extraCharges >= 0) {
            this.extraCharges = extraCharges;
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status != null && !status.trim().isEmpty()) {
            this.status = status.trim().toUpperCase();
        }
    }
    
}
