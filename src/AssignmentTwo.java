import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class AssignmentTwo {

    public static void main(String[] args) {

        // ============ Part 1: Modelling the park's people ============
        // TODO: create Staff and Visitor objects, print all details, sort visitors by age
        System.out.println("===== Part 1: Modelling the park's people =====");

        // Staff members
        Staff alice = new Staff("1001", "Alice", 34, "Ride Operator");
        Staff bob = new Staff("1002", "Bob", 41, "Show Performer");
        System.out.println(alice);
        System.out.println(bob);

        // Visitors
        List<Visitor> visitors = new ArrayList<>();
        visitors.add(new Visitor("2001", "Tom", 10, "Child"));
        visitors.add(new Visitor("2002", "Lily", 28, "Adult"));
        visitors.add(new Visitor("2003", "Sam", 65, "Senior"));
        visitors.add(new Visitor("2004", "Amy", 5)); // 3-arg constructor, ticket type defaults to "Adult"

        System.out.println("\nVisitors before sorting:");
        for (Visitor v : visitors) {
            System.out.println(v);
        }

        Collections.sort(visitors);

        System.out.println("\nVisitors sorted by age:");
        for (Visitor v : visitors) {
            System.out.println(v);
        }

        // Verify equals: visitors with the same ID are treated as the same person
        Visitor v1 = new Visitor("2001", "Tom", 10, "Child");
        Visitor v2 = new Visitor("2001", "Tom", 10, "Child");
        System.out.println("\nSame ID equals? " + v1.equals(v2));

        // ============ Part 2: Modelling the park's attractions ============
        // TODO: create a Ride, a Show and a Toilet; assign/remove an operator;
        //       inspect a ride and a toilet, record the outcome, show it closed during inspection
        System.out.println("\n===== Part 2: Modelling the park's attractions =====");

        // Create one ride, one show and one toilet
        Ride rollerCoaster = new Ride("3001", "Roller Coaster", 4);
        Show magicShow = new Show("4001", "Magic Show", 20);
        Toilet westToilet = new Toilet("5001", "West Toilet");

        System.out.println(rollerCoaster);
        System.out.println(magicShow);
        System.out.println(westToilet);

        // Assign and then remove an operator on the ride
        rollerCoaster.assignOperator(bob);
        System.out.println(rollerCoaster);
        rollerCoaster.removeOperator();
        System.out.println(rollerCoaster);

        // Bob inspects a ride and a toilet through the Inspectable contract
        bob.performInspection(rollerCoaster, "Passed: all safety checks OK");
        bob.performInspection(westToilet, "Passed: clean and functional");

        // ============ Part 3: The waiting line ============
        // TODO: add several visitors to an attraction's line, display the line,
        //       remove the next visitor to be served, display the line again
        System.out.println("\n===== Part 3: The waiting line =====");

        // Add several visitors to the ride's waiting line
        rollerCoaster.addToLine(visitors.get(0)); // Amy
        rollerCoaster.addToLine(visitors.get(1)); // Tom
        rollerCoaster.addToLine(visitors.get(3)); // Sam

        rollerCoaster.displayLine();

        // Serve the next visitor in line
        rollerCoaster.serveNext();

        rollerCoaster.displayLine();

        // ============ Part 4: The visit history ============
        // TODO: record several visitors in history, check whether a visitor appears,
        //       report the count, display history ordered by age and by name+attribute
        System.out.println("\n===== Part 4: The visit history =====");

        // Record some visitors in the history (Tom is served twice)
        rollerCoaster.recordVisit(visitors.get(1)); // Tom
        rollerCoaster.recordVisit(visitors.get(2)); // Lily
        rollerCoaster.recordVisit(visitors.get(3)); // Sam
        rollerCoaster.recordVisit(visitors.get(1)); // Tom again

        // Check whether a visitor appears
        rollerCoaster.hasVisited(visitors.get(2)); // Lily -> true
        rollerCoaster.hasVisited(new Visitor("9999", "Zoe", 30)); // not present -> false

        // Report the count
        rollerCoaster.getHistoryCount();

        // Display in both orders
        rollerCoaster.displayHistory();
        rollerCoaster.displayHistoryByAge();
        rollerCoaster.displayHistoryByNameAndTicket();

        // ============ Part 5: Operating an attraction ============
        // TODO: set up rides and shows, assign operators and waiting visitors, run cycles,
        //       show line / history / cycle count before and after;
        //       include a ride refusing to run (empty queue or closed for inspection)
        //       and a show going ahead to an empty house
        System.out.println("\n===== Part 5: Operating an attraction =====");

        // --- Ride: successful cycle ---
        Ride coaster = new Ride("3101", "Dragon Coaster", 2);
        coaster.assignOperator(alice);
        coaster.addToLine(new Visitor("2101", "Ken", 22, "Adult"));
        coaster.addToLine(new Visitor("2102", "Mia", 19, "Adult"));
        coaster.addToLine(new Visitor("2103", "Leo", 31, "Adult"));
        coaster.displayLine();
        coaster.runCycle();
        coaster.displayLine();
        coaster.displayHistory();
        coaster.getCycleCount();

        // --- Ride: refuses when queue is empty ---
        coaster.runCycle(); // serves the last waiting visitor (Leo)
        coaster.runCycle(); // the line is now empty, so the ride refuses to run

        // --- Ride: refuses while closed for inspection ---
        coaster.addToLine(new Visitor("2104", "Nina", 26, "Adult"));
        coaster.closeForInspection(); // take the ride out of service
        coaster.runCycle(); // refused: closed for inspection
        coaster.reopen(); // back in service

        // --- Alice runs a full inspection (reuses the Part 2 behaviour) ---
        alice.performInspection(coaster, "Passed: brakes checked");

        // --- Show: runs even with an empty house ---
        Show eveningShow = new Show("4101", "Evening Show", 20);
        eveningShow.assignOperator(bob);
        eveningShow.runCycle();
        eveningShow.displayHistory();
        eveningShow.getCycleCount();

        // ============ Part 6: Managing the park ============
        // TODO: register several attractions, look one up by identifier,
        //       report each attraction's seat count and the number of distinct visitors
        System.out.println("\n===== Part 6: Managing the park =====");

        Park park = new Park();
        park.registerAttraction(rollerCoaster);
        park.registerAttraction(coaster);
        park.registerAttraction(eveningShow);

        // Direct lookup by ID (one is present, one is not)
        park.findById("3101");
        park.findById("9999");

        park.reportSeatsServed();
        park.getDistinctVisitorCount();

        // Tom visits a second attraction: seats go up, distinct visitors stay the same
        eveningShow.addToLine(visitors.get(1)); // Tom
        eveningShow.runCycle();
        park.reportSeatsServed();
        park.getDistinctVisitorCount();

        // ============ Part 7: Backing up and restoring the park ============
        // TODO: build a park with attractions (waiting and served visitors), save to file,
        //       load into a fresh park and verify everything matches;
        //       test missing or corrupted file
                // ============ Part 7: Backing up and restoring the park ============
        System.out.println("\n===== Part 7: Backing up and restoring the park =====");

        ParkFileManager fileManager = new ParkFileManager();
        String attractionFile = "attractions.txt";
        String visitFile = "visits.txt";

        // Add one more waiting visitor so the queue is non-empty when saving
        coaster.addToLine(new Visitor("2105", "Paul", 45, "Adult"));

        System.out.println("\n--- Saving the park ---");
        fileManager.savePark(park, attractionFile, visitFile);

        System.out.println("\n--- Restoring into a fresh park ---");
        Park restored = fileManager.loadPark(attractionFile, visitFile);
        System.out.println("\nRestored park state:");
        restored.reportSeatsServed();
        restored.getDistinctVisitorCount();
        for (Attraction a : restored.getAllAttractions()) {
            a.displayHistory();
            a.displayLine();
        }

        // The restored ride kept its operator, so it can still run a cycle
        System.out.println("\n--- Verify the restored ride still works ---");
        Attraction restoredCoaster = restored.findByIdQuiet("3101");
        restoredCoaster.runCycle();

        System.out.println("\n--- Test: missing file ---");
        fileManager.loadPark("no_such_file.txt", visitFile);

        System.out.println("\n--- Test: corrupted file ---");
        try (PrintWriter bad = new PrintWriter(new FileWriter("broken.txt"))) {
            bad.println("Ride,3201,Broken Ride,three,none,none,0,none");
            bad.println("Toilet,3203,Tiny Toilet,1,none,none,0,none");
            bad.println("Ride,3202,Good Ride,5,1001,Alice,34,Ride Operator");
        } catch (IOException e) {
            System.out.println("Setup failed: " + e.getMessage());
        }
        fileManager.loadPark("broken.txt", "no_such_file.txt");

        // ============ Part 8: Running the park concurrently ============
        // TODO: run several attractions concurrently, wait until all finish,
        //       report the final park-wide total of visitors served
        System.out.println("\n===== Part 8: Running the park concurrently =====");

        Park busyPark = new Park();

        Staff carol = new Staff("1003", "Carol", 29, "Ride Operator");
        Staff dave = new Staff("1004", "Dave", 37, "Show Performer");

        Ride thunder = new Ride("6001", "Thunder Ride", 2);
        Ride splash = new Ride("6002", "Splash Ride", 2);
        Show circus = new Show("6003", "Circus Show", 3);

        thunder.assignOperator(carol);
        splash.assignOperator(carol);
        circus.assignOperator(dave);

        busyPark.registerAttraction(thunder);
        busyPark.registerAttraction(splash);
        busyPark.registerAttraction(circus);

        // Give every attraction a line of ten visitors (quietly, to keep the log readable)
        String[] names = { "Ann", "Ben", "Cal", "Dan", "Eve",
                "Fay", "Gus", "Hal", "Ivy", "Jon" };
        int nextId = 7000;
        for (Attraction a : busyPark.getAllAttractions()) {
            for (String n : names) {
                a.addToLineQuiet(new Visitor(String.valueOf(nextId++), n, 20, "Adult"));
            }
        }

        ParkOperations operations = new ParkOperations();
        operations.runParkConcurrently(busyPark, 2);

        busyPark.reportSeatsServed();
        System.out.println("Park-wide total served in this concurrent run: "
                + operations.getTotalServed());

    }
}