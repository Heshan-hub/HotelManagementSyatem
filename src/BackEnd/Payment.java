/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;
import java.time.LocalDateTime;
/**
 *
 * @author Anuradha
 */
public class Payment {
    private int paymentId;
    private int bookingId;
    private double amount;
    private String paymentMethod; // e.g., CASH, CARD, BANK_TRANSFER
    private LocalDateTime paymentDate;
    private String status;        // e.g., PAID, PENDING, REFUNDED

    // Default constructor
    public Payment() {
        this.paymentDate = LocalDateTime.now();
        this.status = "PENDING";
    }

    // Parameterized constructor
    public Payment(int paymentId, int bookingId, double amount, String paymentMethod,
                   LocalDateTime paymentDate, String status) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        if (amount >= 0) {
            this.amount = amount;
        }
        if (paymentMethod != null && !paymentMethod.trim().isEmpty()) {
            this.paymentMethod = paymentMethod.trim().toUpperCase();
        }
        this.paymentDate = (paymentDate != null) ? paymentDate : LocalDateTime.now();
        if (status != null && !status.trim().isEmpty()) {
            this.status = status.trim().toUpperCase();
        } else {
            this.status = "PENDING";
        }
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount >= 0) {
            this.amount = amount;
        }
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod != null && !paymentMethod.trim().isEmpty()) {
            this.paymentMethod = paymentMethod.trim().toUpperCase();
        }
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        if (paymentDate != null) {
            this.paymentDate = paymentDate;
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
