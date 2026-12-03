public class Ride extends Attraction implements Inspectable {

    private boolean closed;
    private String inspectionResult;

    public Ride(String id, String name, int batchSize) {
        super(id, name, batchSize);
        this.closed = false;
        this.inspectionResult = "Not inspected yet";
    }

    // Ride runs only when it has an operator and is not closed for inspection
    @Override
    public boolean canRun() {
        return getOperator() != null && !closed;
    }

    // --- Inspectable contract ---

    @Override
    public void closeForInspection() {
        this.closed = true;
        System.out.println(getName() + " is closed for inspection.");
    }

    @Override
    public void reopen() {
        this.closed = false;
        System.out.println(getName() + " passed inspection and reopened.");
    }

    @Override
    public boolean isClosed() {
        return closed;
    }

    @Override
    public void recordInspectionResult(String result) {
        this.inspectionResult = result;
    }

    @Override
    public String getInspectionResult() {
        return inspectionResult;
    }
}
