class Person {
  String name;
  int age;

  Person(this.name, this.age);
}

void main() {
  Person s1 = Person("Brit", 20);

  print(s1.name + ", " + s1.age.toString());
}
