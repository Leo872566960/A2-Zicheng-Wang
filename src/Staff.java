public class Staff {
    
    private String id;
    private String name;
    private int age;
    private String position;

    public Staff(String id, String name, int age, String position) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.position = position;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    // Inspect an Inspectable item: close it, record the result, then reopen it
    public void performInspection(Inspectable item, String result) {
        System.out.println("\n" + name + " starts inspecting " + item);
        item.closeForInspection();
        System.out.println("Closed during inspection? " + item.isClosed());
        item.recordInspectionResult(result);
        item.reopen();
        System.out.println("Inspection result: " + item.getInspectionResult());
    }

    @Override
    public String toString() {
        return "Staff [ID=" + id + ", name=" + name + ", age=" + age + ", position=" + position + "]";
    }
}
