abstract class AttendanceEmployee {
    private final String policyCode;
    protected String name;
    protected int absentDays;

    AttendanceEmployee(String policyCode, String name, int absentDays) {
        this.policyCode = policyCode;
        this.name = name;
        this.absentDays = absentDays;
    }

    abstract double calculateDeduction();

    void recordAttendance() {
        System.out.println("Attendance recorded for " + name);
    }

    void generateReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Employee: " + name);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Salary Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends AttendanceEmployee {
    private double dailySalary;

    PermanentEmployee(String code, String name, int absentDays, double dailySalary) {
        super(code, name, absentDays);
        this.dailySalary = dailySalary;
    }

    double calculateDeduction() {
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends AttendanceEmployee {
    private double fixedDeduction;

    ContractEmployee(String code, String name, int absentDays, double fixedDeduction) {
        super(code, name, absentDays);
        this.fixedDeduction = fixedDeduction;
    }

    double calculateDeduction() {
        return absentDays * fixedDeduction;
    }
}

public class EmployeeAttendanceSystem {
    public static void main(String[] args) {
        AttendanceEmployee e1 = new PermanentEmployee("POL01", "Ravi", 2, 1000);
        AttendanceEmployee e2 = new ContractEmployee("POL02", "Divya", 3, 700);

        e1.recordAttendance();
        e1.generateReport();

        System.out.println();

        e2.recordAttendance();
        e2.generateReport();
    }
}
