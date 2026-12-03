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

    @Override
    public String toString() {
        return "Staff [ID=" + id + ", name=" + name + ", age=" + age + ", position=" + position + "]";
    }
}
