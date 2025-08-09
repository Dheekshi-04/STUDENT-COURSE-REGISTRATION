package dheekshi;
class Student {
    String name;
    int id;
    String course;

    // Constructor
    Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.course = "";
    }
    void registerCourse(String courseName) {
        course = courseName;
        System.out.println("Course registered: " + course);
    }
    void dropCourse() {
        System.out.println("Course dropped: " + course);
        course = "";
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Course: " + (course.isEmpty() ? "None" : course));
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Dheekshithaa", 027);

        s1.registerCourse("object oriented programming");
        s1.displayInfo();

        s1.dropCourse();
        s1.displayInfo();
    }
}