public class Q1 {
    static class Employee {
        int id;
        String name;
        Employee(int id, String name) { this.id = id; this.name = name; }
        protected double calculateSalary() { return 0; }
    }

    static class PermanentEmployee extends Employee {
        double basicSalary;
        PermanentEmployee(int id, String name, double salary) {
            super(id, name); basicSalary = salary;
        }
        @Override protected double calculateSalary() {
            return basicSalary + basicSalary * 0.20 + basicSalary * 0.10;
        }
    }

    static class ContractEmployee extends Employee {
        int days; double dailyWage;
        ContractEmployee(int id, String name, int days, double wage) {
            super(id, name); this.days = days; dailyWage = wage;
        }
        @Override protected double calculateSalary() { return days * dailyWage; }
    }

    static class Intern extends Employee {
        Intern(int id, String name) { super(id, name); }
        @Override protected double calculateSalary() { return 12000; }
    }

    public static void main(String[] args) {
        Employee e;
        e = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Permanent Salary: " + e.calculateSalary());
        e = new ContractEmployee(102, "Bala", 20, 1000);
        System.out.println("Contract Salary: " + e.calculateSalary());
        e = new Intern(103, "Kumar");
        System.out.println("Intern Stipend: " + e.calculateSalary());
    }
}