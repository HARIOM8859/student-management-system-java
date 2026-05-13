package StudentManagementSystem;

public class Main {
    public static void main(String[] args) {
        Student s0 = new Student("Hariom","231B125", 20, "Java FullStack", 6.67);
        Student s1 = new Student("Rishi","231B126", 21, "AIML", 7.07);
        Student s2 = new Student("Aman","231B127", 19, "Java", 7.67);
        Student s3 = new Student("om","231B128", 16, "DSA", 6.92);
        Features f1 = new Features();
        f1.add(s0);
        f1.add(s1);
        f1.add(s2);
        f1.add(s3);
        f1.view();
        f1.search("231B126");
        f1.search("999X999");
        f1.update("231B125", 7.03);
        f1.view();
        f1.delete("Rishi");
        f1.view();
    }
}
