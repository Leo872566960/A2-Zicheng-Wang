import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AssignmentTwo {

    public static void main(String[] args) {

        // ============ Part 1: Modelling the park's people ============
        // TODO: create Staff and Visitor objects, print all details, sort visitors by age
        System.out.println("===== Part 1: Modelling the park's people =====");

// 员工
Staff alice = new Staff("1001", "Alice", 34, "Ride Operator");
Staff bob = new Staff("1002", "Bob", 41, "Show Performer");
System.out.println(alice);
System.out.println(bob);

// 游客
List<Visitor> visitors = new ArrayList<>();
visitors.add(new Visitor("2001", "Tom", 10, "Child"));
visitors.add(new Visitor("2002", "Lily", 28, "Adult"));
visitors.add(new Visitor("2003", "Sam", 65, "Senior"));
visitors.add(new Visitor("2004", "Amy", 5));

System.out.println("\nVisitors before sorting:");
for (Visitor v : visitors) {
    System.out.println(v);
}

Collections.sort(visitors);

System.out.println("\nVisitors sorted by age:");
for (Visitor v : visitors) {
    System.out.println(v);
}

// 验证 equals：ID 相同即视为同一游客
Visitor v1 = new Visitor("2001", "Tom", 10, "Child");
Visitor v2 = new Visitor("2001", "Tom", 10, "Child");
System.out.println("\nSame ID equals? " + v1.equals(v2));

        // ============ Part 2: Modelling the park's attractions ============
        // TODO: create a Ride, a Show and a Toilet; assign/remove an operator;
        //       inspect a ride and a toilet, record the outcome, show it closed during inspection

        // ============ Part 3: The waiting line ============
        // TODO: add several visitors to an attraction's line, display the line,
        //       remove the next visitor to be served, display the line again

        // ============ Part 4: The visit history ============
        // TODO: record several visitors in history, check whether a visitor appears,
        //       report the count, display history ordered by age and by name+attribute

        // ============ Part 5: Operating an attraction ============
        // TODO: set up rides and shows, assign operators and waiting visitors, run cycles,
        //       show line / history / cycle count before and after;
        //       include a ride refusing to run (empty queue or closed for inspection)
        //       and a show going ahead to an empty house

        // ============ Part 6: Managing the park ============
        // TODO: register several attractions, look one up by identifier,
        //       report each attraction's seat count and the number of distinct visitors

        // ============ Part 7: Backing up and restoring the park ============
        // TODO: build a park with attractions (waiting and served visitors), save to file,
        //       load into a fresh park and verify everything matches;
        //       test missing or corrupted file

        // ============ Part 8: Running the park concurrently ============
        // TODO: run several attractions concurrently, wait until all finish,
        //       report the final park-wide total of visitors served
    }
}
