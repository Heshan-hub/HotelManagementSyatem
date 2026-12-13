/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Anuradha
 */
public class BookingDAO {
    private static final List<Booking> bookings = new ArrayList<>();
    private static int nextBookingId = 1;

    private final GuestDAO guestDAO = new GuestDAO();
    private final RoomDAO roomDAO = new RoomDAO();

    // Create a new room booking
    public Booking createBooking(int guestId, int roomId, LocalDate checkIn, LocalDate checkOut)
            throws InvalidInputException {

        Guest guest = guestDAO.findById(guestId);
        if (guest == null) {
            throw new InvalidInputException("Invalid guest selected.");
        }

        Room room = roomDAO.findById(roomId);
        if (room == null) {
            throw new InvalidInputException("Invalid room selected.");
        }

        if (!"AVAILABLE".equalsIgnoreCase(room.getStatus())) {
            throw new InvalidInputException("Room " + room.getRoomNumber() + " is not available.");
        }

        if (checkIn == null || checkOut == null || !checkOut.isAfter(checkIn)) {
            throw new InvalidInputException("Check-out date must be after check-in date.");
        }

        Booking booking = new Booking(
                nextBookingId++,
                guestId,
                roomId,
                checkIn,
                checkOut,
                room.getPricePerNight(),
                0.0,
                "CONFIRMED"
        );

        bookings.add(booking);
        room.setStatus("OCCUPIED");
        return booking;
    }

    // Mark booking as checked-in
    public void checkIn(int bookingId) throws InvalidInputException {
        Booking booking = findById(bookingId);
        if (booking == null) {
            throw new InvalidInputException("Booking not found.");
        }
        booking.setStatus("CHECKED_IN");

        Room room = roomDAO.findById(booking.getRoomId());
        if (room != null) {
            room.setStatus("OCCUPIED");
        }
    }

    // Check-out booking, apply extra charges, and return total bill
    public double checkOut(int bookingId, double extraCharges) throws InvalidInputException {
        Booking booking = findById(bookingId);
        if (booking == null) {
            throw new InvalidInputException("Booking not found.");
        }
        if (extraCharges < 0) {
            throw new InvalidInputException("Extra charges cannot be negative.");
        }

        booking.setExtraCharges(extraCharges);
        booking.setStatus("CHECKED_OUT");

        Room room = roomDAO.findById(booking.getRoomId());
        if (room != null) {
            room.setStatus("DIRTY");
        }

        return booking.calculateBill();
    }

    // Record payment and export a simple .txt receipt
    public Payment recordPaymentAndExportReceipt(int bookingId, String paymentMethod)
            throws InvalidInputException {

        Booking booking = findById(bookingId);
        if (booking == null) {
            throw new InvalidInputException("Booking not found.");
        }
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new InvalidInputException("Payment method is required.");
        }

        double totalAmount = booking.calculateBill();
        Payment payment = new Payment(
                bookingId,
                bookingId,
                totalAmount,
                paymentMethod,
                LocalDateTime.now(),
                "PAID"
        );

        String fileName = "receipt_booking_" + bookingId + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("=== HOTEL PAYMENT RECEIPT ===");
            writer.newLine();
            writer.write("Booking ID : " + booking.getBookingId());
            writer.newLine();
            writer.write("Guest ID   : " + booking.getGuestId());
            writer.newLine();
            writer.write("Room ID    : " + booking.getRoomId());
            writer.newLine();
            writer.write("Nights     : " + booking.getNights());
            writer.newLine();
            writer.write("Rate/Night : " + booking.getRoomRatePerNight());
            writer.newLine();
            writer.write("Extras     : " + booking.getExtraCharges());
            writer.newLine();
            writer.write("Total Paid : " + payment.getAmount());
            writer.newLine();
            writer.write("Method     : " + payment.getPaymentMethod());
            writer.newLine();
            writer.write("Date/Time  : " + payment.getPaymentDate());
            writer.newLine();
        } catch (IOException e) {
            throw new InvalidInputException("Failed to write receipt file: " + e.getMessage());
        }

        return payment;
    }

    public Booking findById(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                return b;
            }
        }
        return null;
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }
}
