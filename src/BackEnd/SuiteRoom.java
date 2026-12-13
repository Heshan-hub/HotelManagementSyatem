/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;

/**
 *
 * @author Anuradha
 */
public class SuiteRoom extends Room{
    private double serviceChargeRate; // e.g., 0.10 for 10% suite service charge

    // Default constructor
    public SuiteRoom() {
        super();
        setRoomType("SUITE");
        this.serviceChargeRate = 0.10;
    }

    // Parameterized constructor
    public SuiteRoom(int roomId, String roomNumber, double pricePerNight, String status, double serviceChargeRate) {
        super(roomId, roomNumber, "SUITE", pricePerNight, status);
       if (serviceChargeRate >= 0) {
            this.serviceChargeRate = serviceChargeRate;
        }
    }

    @Override
    public double calculateStayCost(int nights) {
        double baseCost = super.calculateStayCost(nights);
        return baseCost + (baseCost * serviceChargeRate);
    }

    public double getServiceChargeRate() {
        return serviceChargeRate;
    }

    public void setServiceChargeRate(double serviceChargeRate) {
        if (serviceChargeRate >= 0) {
            this.serviceChargeRate = serviceChargeRate;
        }
    }

    
}
