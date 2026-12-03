import java.util.LinkedList;
import java.util.Queue;

public abstract class Attraction {

    private String id;
    private String name;
    private Staff operator;
    private int batchSize;
    private Queue<Visitor> waitingLine = new LinkedList<>();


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
