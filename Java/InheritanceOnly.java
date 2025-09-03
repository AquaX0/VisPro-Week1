class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    // No overriding, just a new method
    void bark() {
        System.out.println("Dog barks");
    }
}

public class InheritanceOnly {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound(); 
        d.bark();   
    }
}
