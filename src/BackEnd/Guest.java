/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;

/**
 *
 * @author Anuradha
 */
public class Guest extends Person {
    private String nicOrPassport;

    // Default constructor
    public Guest() {
        super();
    }

    // Parameterized constructor using parent Person fields + Guest field
    public Guest(int id, String fullName, String phone, String email, String nicOrPassport) {
        super(id, fullName, phone, email);
        this.nicOrPassport = nicOrPassport;
    }

    public String getNicOrPassport() {
        return nicOrPassport;
    }

    public void setNicOrPassport(String nicOrPassport) {
        if (nicOrPassport != null) {
            this.nicOrPassport = nicOrPassport.trim();
        }
    }
    
}
