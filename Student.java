public class Student {
    String name;
    String rollNumber;
    double marks1;
    double marks2;
    double marks3;

    public Student(String name, String rollNumber,
                   double marks1, double marks2, double marks3) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    public double average() {
        return (marks1 + marks2 + marks3) / 3;
    }
}
