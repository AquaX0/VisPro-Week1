class Student {
    private String name;
    private int id;

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }
}

public class encapsulation {
    public static void main(String[] args) {
        Student student = new Student();
        student.setName("Brit");
        student.setId(1);

        System.out.println("Name: " + student.getName() + ", ID: " + student.getId());
    }
}
