abstract class Activity {
    abstract void eat();
    abstract void sleep();
}

class Person extends Activity {
    @Override
    void eat() {
        System.out.println("I am eating");
    }

    @Override
    void sleep() {
        System.out.println("I am sleeping");
    }
}

public class abstraction {
    public static void main(String[] args) {
        Person kevin = new Person();
        kevin.eat();
        kevin.sleep();
    }
}
