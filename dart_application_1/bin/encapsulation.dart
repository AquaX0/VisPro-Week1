class Student {
  String? _name; // private in Dart (underscore makes it private to the library)
  int? _id;

  String? get name => _name;
  int? get id => _id;

  set name(String? name) => _name = name;
  set id(int? id) => _id = id;
}

void main() {
  Student student = Student();
  student.name = "Brit"; 
  student.id = 1;      

  print("Name: ${student.name}, ID: ${student.id}");
}