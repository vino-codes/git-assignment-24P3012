public class GradeTracker {
    public static void main(String[] args) {

        Student s1 = new Student("Ali", "101", 85, 90, 80);
        Student s2 = new Student("Ahmed", "102", 75, 80, 70);
        Student s3 = new Student("Sara", "103", 90, 95, 88);

        System.out.println(s1.name + " Average: " + s1.average());
        System.out.println(s2.name + " Average: " + s2.average());
        System.out.println(s3.name + " Average: " + s3.average());
    }
}
