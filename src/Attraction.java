import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public abstract class Attraction {

    private String id;
    private String name;
    private Staff operator;
    private int batchSize;
    private Queue<Visitor> waitingLine = new LinkedList<>();
    private List<Visitor> visitHistory = new ArrayList<>();
    private int cycleCount = 0;

    public Attraction(String id, String name, int batchSize) {
        this.id = id;
        this.name = name;
        this.batchSize = batchSize;
        this.operator = null;
    }

    // Assign an operator to this attraction
    public void assignOperator(Staff staff) {
        this.operator = staff;
        System.out.println("Operator " + staff.getName() + " assigned to " + name);
    }

    // Remove the current operator
    public void removeOperator() {
        String operatorName = operator != null ? operator.getName() : "none";
        System.out.println("Operator " + operatorName + " removed from " + name);
        this.operator = null;
    }

    // Rule for whether a cycle may run; implemented differently by each subclass
    public abstract boolean canRun();

    // Add a visitor to the waiting line
    public void addToLine(Visitor visitor) {
        waitingLine.offer(visitor);
        System.out.println(visitor.getName() + " joined the line for " + name);
    }

    // Remove and return the next visitor to be served; null if the line is empty
    public Visitor serveNext() {
        if (waitingLine.isEmpty()) {
            System.out.println("No one is waiting for " + name);
            return null;
        }
        Visitor next = waitingLine.poll();
        System.out.println(next.getName() + " is next to be served at " + name);
        return next;
    }

    // Display all waiting visitors in queue order
    public void displayLine() {
        System.out.println("Waiting line for " + name + ":");
        if (waitingLine.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }
        int position = 1;
        for (Visitor v : waitingLine) {
            System.out.println("  " + position + ". " + v);
            position++;
        }
    }

    // Record a visitor in the visit history
    public void recordVisit(Visitor visitor) {
        visitHistory.add(visitor);
        System.out.println(visitor.getName() + " recorded in the visit history of " + name);
    }

    // Check whether a visitor already appears in the history
    public boolean hasVisited(Visitor visitor) {
        boolean found = visitHistory.contains(visitor);
        System.out.println(visitor.getName() + (found ? " IS" : " is NOT")
                + " in the visit history of " + name);
        return found;
    }

    // Report how many visits have been recorded
    public int getHistoryCount() {
        System.out.println(name + " has recorded " + visitHistory.size() + " visit(s)");
        return visitHistory.size();
    }

    // Display the history in the order visitors were served
    public void displayHistory() {
        System.out.println("Visit history of " + name + " (service order):");
        printVisitors(visitHistory);
    }

    // Display the history ordered by visitor age (uses Visitor.compareTo)
    public void displayHistoryByAge() {
        List<Visitor> sorted = new ArrayList<>(visitHistory);
        Collections.sort(sorted);
        System.out.println("Visit history of " + name + " (ordered by age):");
        printVisitors(sorted);
    }

    // Display the history ordered by name, then by ticket type
    public void displayHistoryByNameAndTicket() {
        List<Visitor> sorted = new ArrayList<>(visitHistory);
        sorted.sort(Comparator.comparing(Visitor::getName)
                .thenComparing(Visitor::getTicketType));
        System.out.println("Visit history of " + name + " (ordered by name, then ticket type):");
        printVisitors(sorted);
    }

    // Helper: print a collection of visitors, one per line
    private void printVisitors(List<Visitor> list) {
        if (list.isEmpty()) {
            System.out.println("  (none)");
            return;
        }
        int index = 1;
        for (Visitor v : list) {
            System.out.println("  " + index + ". " + v);
            index++;
        }
    }

    // Whether there is at least one visitor waiting
    protected boolean hasWaitingVisitors() {
        return !waitingLine.isEmpty();
    }

    // Reason why a cycle cannot run; null when it can run
    protected abstract String getBlockReason();

    // Run one cycle: serve up to batchSize visitors, record them, count the cycle
    // Synchronized so two threads can never serve the same line at once;
    // returns how many visitors were served so callers can add to a park-wide total
    public synchronized int runCycle() {
        if (!canRun()) {
            System.out.println(name + " refused to run: " + getBlockReason());
            return 0;
        }
        List<Visitor> served = new ArrayList<>();
        for (int i = 0; i < batchSize && !waitingLine.isEmpty(); i++) {
            Visitor v = waitingLine.poll();
            served.add(v);
            visitHistory.add(v);
        }
        cycleCount++;
        System.out.println(name + " completed cycle #" + cycleCount
                + ", serving " + served.size() + " visitor(s)");
        for (Visitor v : served) {
            System.out.println("  - " + v.getName());
        }
        return served.size();
    }

    // How many cycles this attraction has run today
    public int getCycleCount() {
        System.out.println(name + " has run " + cycleCount + " cycle(s)");
        return cycleCount;
    }

    // Total number of seats served (same visitor served twice counts twice)
    public int getSeatsServed() {
        return visitHistory.size();
    }

    // A copy of the visit history
    public List<Visitor> getVisitHistory() {
        return new ArrayList<>(visitHistory);
    }

    // Snapshot of the waiting line, in queue order
    public List<Visitor> getWaitingLine() {
        return new ArrayList<>(waitingLine);
    }

    // Clear both the waiting line and the visit history
    public void clearState() {
        waitingLine.clear();
        visitHistory.clear();
        cycleCount = 0;
    }

     // Restore a served visitor without logging (used when loading a backup)
    public void recordVisitQuiet(Visitor visitor) {
        visitHistory.add(visitor);
    }

    // Restore a waiting visitor without logging (used when loading a backup)
    public void addToLineQuiet(Visitor visitor) {
        waitingLine.offer(visitor);
    }

    // Restore an operator without logging (used when loading a backup)
    public void assignOperatorQuiet(Staff staff) {
        this.operator = staff;
    }

    // Plain accessors for the basic attributes
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Staff getOperator() {
        return operator;
    }

    public int getBatchSize() {
        return batchSize;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [ID=" + id + ", name=" + name
                + ", batchSize=" + batchSize + ", operator="
                + (operator != null ? operator.getName() : "none") + "]";
    }
}
