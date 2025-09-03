abstract class Activity {
  void eat();
  void sleep();
}

class Person extends Activity {
  @override
  void eat() {
    print("I am eating");
  }

  @override
  void sleep() {
    print("I am sleeping");
  }
}
void main() {
  Person kevin = Person();
  kevin.eat();
  kevin.sleep();
}