class Person {
  void job() {
    print("I have a job.");
  }
}

class Painter extends Person {
  @override
  void job() {
    print("My job is a painter.");
  }
}

void main() {
  Person p = Painter();
  p.job(); 
}
