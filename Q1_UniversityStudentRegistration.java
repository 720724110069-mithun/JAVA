class Student {
    int studentId;
    String name;
    static int totalStudents = 0;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
    }

    static void displayTotal() {
        System.out.println("Total Registrations: " + totalStudents);
    }
}

public class Q1_UniversityStudentRegistration {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala");
        Student s3 = new Student(103, "Charan");
        Student s4 = new Student(104, "Deepak");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.displayTotal();
    }
}
