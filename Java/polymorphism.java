class Person {
    void job() {
        System.out.println("I have a job.");
    }
}

class Painter extends Person {
    @Override
    void job() {
        System.out.println("My job is a painter.");
    }
}

public class polymorphism {
    public static void main(String[] args) {
        Person p = new Painter(); // polymorphism
        p.job();  // Output: My job is a painter.
    }
}
