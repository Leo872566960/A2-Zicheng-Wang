public class Toilet implements Inspectable {

    private String id;
    private String name;
    private boolean closed;
    private String inspectionResult;

    public Toilet(String id, String name) {
        this.id = id;
        this.name = name;
        this.closed = false;
        this.inspectionResult = "Not inspected yet";
    }

    @Override
    public void closeForInspection() {
        this.closed = true;
        System.out.println(name + " is closed for inspection.");
    }

    @Override
    public void reopen() {
        this.closed = false;
        System.out.println(name + " passed inspection and reopened.");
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

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Toilet [ID=" + id + ", name=" + name + ", closed=" + closed
                + ", inspectionResult=" + inspectionResult + "]";
    }
}
