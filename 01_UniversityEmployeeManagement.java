abstract class Employee {
    private final int employeeId;
    private final String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    private double basicSalary;
    private double allowance;

    TeachingStaff(int id, String name, double basicSalary, double allowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {
    private double monthlySalary;
    private double bonus;

    AdministrativeStaff(int id, String name, double monthlySalary, double bonus) {
        super(id, name);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    double calculateSalary() {
        return monthlySalary + bonus;
    }
}

public class UniversityEmployeeManagement {
    public static void main(String[] args) {
        Employee teacher = new TeachingStaff(101, "Arun", 35000, 5000);
        Employee admin = new AdministrativeStaff(102, "Priya", 28000, 3000);

        teacher.displayDetails();
        System.out.println();
        admin.displayDetails();
    }
}
