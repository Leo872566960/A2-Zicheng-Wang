import java.util.Objects;

public class Visitor implements Comparable<Visitor> {
    private String id;
    private String name;
    private int age;
    private String ticketType;

    public Visitor(String id, String name, int age, String ticketType) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.ticketType = ticketType;
    }

    public Visitor(String id, String name, int age) {
        this(id, name, age, "Adult");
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

    public String getTicketType() {
        return ticketType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return Objects.equals(id, visitor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public int compareTo(Visitor other) {
        return this.age - other.age;
    }

    @Override
    public String toString() {
        return "Visitor [ID=" + id + ", name=" + name + ", age=" + age + ", ticketType=" + ticketType + "]";
    }
}
