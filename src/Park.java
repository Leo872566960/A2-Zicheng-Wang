import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Park {

    private Map<String, Attraction> attractions = new HashMap<>();

    // Register an attraction, keyed by its identifier
    public void registerAttraction(Attraction attraction) {
        attractions.put(attraction.getId(), attraction);
        System.out.println("Registered attraction: " + attraction.getName()
                + " (ID=" + attraction.getId() + ")");
    }

    // Look an attraction up directly by its identifier
    public Attraction findById(String id) {
        Attraction found = attractions.get(id);
        if (found == null) {
            System.out.println("No attraction found with ID " + id);
        } else {
            System.out.println("Found attraction " + id + ": " + found.getName());
        }
        return found;
    }

    // Report how many seats each attraction has served
    public void reportSeatsServed() {
        System.out.println("Seats served per attraction:");
        for (Attraction a : attractions.values()) {
            System.out.println("  " + a.getName() + ": " + a.getSeatsServed() + " seat(s)");
        }
    }

    // Count distinct visitors across the whole park (a repeat visitor counts once)
    public int getDistinctVisitorCount() {
        Set<Visitor> distinct = new HashSet<>();
        for (Attraction a : attractions.values()) {
            distinct.addAll(a.getVisitHistory());
        }
        System.out.println("Distinct visitors admitted park-wide: " + distinct.size());
        return distinct.size();
    }

    // Look up without printing (used while restoring from a backup file)
    public Attraction findByIdQuiet(String id) {
        return attractions.get(id);
    }

    // All registered attractions
    public List<Attraction> getAllAttractions() {
        return new ArrayList<>(attractions.values());
    }
}
