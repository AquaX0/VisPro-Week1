class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class classobj {
    public static void main(String[] args) {
        Person s1 = new Person("Brit", 20);
        System.out.println(s1.name + ", " + s1.age);
    }
}
