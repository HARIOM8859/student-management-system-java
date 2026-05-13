package StudentManagementSystem;

public class Student {
    String Name;
    String ID;
    int Age;
    String Course;
    double CGPA;
    Student(String Name, String ID, int Age, String Course, double CGPA){
        this.Name = Name;
        this.ID = ID;
        this.Age = Age;
        this.Course = Course;
        this.CGPA = CGPA;
    }
}
