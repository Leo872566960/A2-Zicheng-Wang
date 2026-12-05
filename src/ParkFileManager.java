import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ParkFileManager {

    // Save every attraction and its visitors to two comma-separated files
    public void savePark(Park park, String attractionFile, String visitFile) {
        List<Attraction> all = park.getAllAttractions();

        try (PrintWriter writer = new PrintWriter(new FileWriter(attractionFile))) {
            for (Attraction a : all) {
                String type = a.getClass().getSimpleName();
                String operator = "none,none,0,none";
                if (a.getOperator() != null) {
                    Staff s = a.getOperator();
                    operator = s.getId() + "," + s.getName() + ","
                            + s.getAge() + "," + s.getPosition();
                }
                writer.println(type + "," + a.getId() + "," + a.getName() + ","
                        + a.getBatchSize() + "," + operator);
            }
            System.out.println("Saved " + all.size() + " attraction(s) to " + attractionFile);
        } catch (IOException e) {
            System.out.println("Could not save attractions: " + e.getMessage());
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(visitFile))) {
            for (Attraction a : all) {
                for (Visitor v : a.getVisitHistory()) {
                    writer.println(toVisitLine(a.getId(), "SERVED", v));
                }
                for (Visitor v : a.getWaitingLine()) {
                    writer.println(toVisitLine(a.getId(), "WAITING", v));
                }
            }
            System.out.println("Saved visitor records to " + visitFile);
        } catch (IOException e) {
            System.out.println("Could not save visitors: " + e.getMessage());
        }
    }

    // Build one line of the visit file
    private String toVisitLine(String attractionId, String status, Visitor v) {
        return attractionId + "," + status + "," + v.getId() + ","
                + v.getName() + "," + v.getAge() + "," + v.getTicketType();
    }

    // Load a park back from the two files
    public Park loadPark(String attractionFile, String visitFile) {
        Park park = new Park();

        File file = new File(attractionFile);
        if (!file.exists()) {
            System.out.println("Backup file not found: " + attractionFile);
            return park;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(",");
                if (parts.length != 8) {
                    System.out.println("Skipping malformed line " + lineNumber + ": " + line);
                    continue;
                }
                try {
                    String type = parts[0].trim();
                    String id = parts[1].trim();
                    String name = parts[2].trim();
                    int batchSize = Integer.parseInt(parts[3].trim());
                    Attraction a = createAttraction(type, id, name, batchSize);
                    if (a == null) {
                        System.out.println("Unknown attraction type on line " + lineNumber + ": " + type);
                        continue;
                    }
                    // Restore the operator details when one was saved
                    if (!parts[4].trim().equals("none")) {
                        Staff operator = new Staff(parts[4].trim(), parts[5].trim(),
                                Integer.parseInt(parts[6].trim()), parts[7].trim());
                        a.assignOperatorQuiet(operator);
                    }
                    park.registerAttraction(a);
                } catch (NumberFormatException e) {
                    System.out.println("Bad number on line " + lineNumber + ": " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read attractions: " + e.getMessage());
        }

        loadVisitors(park, visitFile);
        return park;
    }

    // Create the right subclass for a saved type name
    private Attraction createAttraction(String type, String id, String name, int batchSize) {
        if (type.equals("Ride")) {
            return new Ride(id, name, batchSize);
        } else if (type.equals("Show")) {
            return new Show(id, name, batchSize);
        }
        return null;
    }

    // Rebuild the served history and the waiting lines
    private void loadVisitors(Park park, String visitFile) {
        File file = new File(visitFile);
        if (!file.exists()) {
            System.out.println("Visitor file not found: " + visitFile);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(",");
                if (parts.length != 6) {
                    System.out.println("Skipping malformed visitor line " + lineNumber + ": " + line);
                    continue;
                }
                Attraction a = park.findByIdQuiet(parts[0].trim());
                if (a == null) {
                    System.out.println("No attraction for visitor line " + lineNumber);
                    continue;
                }
                try {
                    String status = parts[1].trim();
                    Visitor v = new Visitor(parts[2].trim(), parts[3].trim(),
                            Integer.parseInt(parts[4].trim()), parts[5].trim());
                    if (status.equals("SERVED")) {
                        a.recordVisitQuiet(v);
                    } else {
                        a.addToLineQuiet(v);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Bad age on visitor line " + lineNumber + ": " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read visitors: " + e.getMessage());
        }
    }
}
