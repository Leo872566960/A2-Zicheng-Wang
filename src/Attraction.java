public abstract class Attraction {

    private String id;
    private String name;
    private Staff operator;
    private int batchSize;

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
