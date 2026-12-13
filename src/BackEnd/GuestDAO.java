/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Anuradha
 */
public class GuestDAO {
    private static final List<Guest> guests = new ArrayList<>();
    private static int nextGuestId = 1;

    static {
        // Sample guest for quick testing
        guests.add(new Guest(nextGuestId++, "Nimal Perera", "0771234567", "nimal@example.com", "199812345678"));
    }

    // Register a new guest (validates input and blocks duplicate NIC/Passport)
    public Guest registerGuest(Guest guest) throws InvalidInputException, DuplicateRecordException {
        if (guest == null) {
            throw new InvalidInputException("Guest details cannot be null.");
        }
        if (guest.getFullName() == null || guest.getFullName().trim().isEmpty()) {
            throw new InvalidInputException("Guest full name is required.");
        }
        if (guest.getPhone() == null || guest.getPhone().trim().isEmpty()) {
            throw new InvalidInputException("Phone number is required.");
        }
        if (guest.getNicOrPassport() == null || guest.getNicOrPassport().trim().isEmpty()) {
            throw new InvalidInputException("NIC or Passport number is required.");
        }

        String nic = guest.getNicOrPassport().trim();
        for (Guest existing : guests) {
            if (existing.getNicOrPassport() != null
                    && existing.getNicOrPassport().equalsIgnoreCase(nic)) {
                throw new DuplicateRecordException("A guest with NIC/Passport '" + nic + "' already exists.");
            }
        }

        guest.setNicOrPassport(nic);
        guest.setId(nextGuestId++);
        guests.add(guest);
        return guest;
    }

    // Search guests by name or NIC/Passport
    public List<Guest> searchGuests(String keyword) {
        List<Guest> matches = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllGuests();
        }

        String key = keyword.trim().toLowerCase();
        for (Guest g : guests) {
            boolean nameMatch = g.getFullName() != null && g.getFullName().toLowerCase().contains(key);
            boolean nicMatch = g.getNicOrPassport() != null && g.getNicOrPassport().toLowerCase().contains(key);
            boolean phoneMatch = g.getPhone() != null && g.getPhone().contains(key);
            if (nameMatch || nicMatch || phoneMatch) {
                matches.add(g);
            }
        }
        return matches;
    }

    public Guest findById(int guestId) {
        for (Guest g : guests) {
            if (g.getId() == guestId) {
                return g;
            }
        }
        return null;
    }

    public List<Guest> getAllGuests() {
        return new ArrayList<>(guests);
    }
}
