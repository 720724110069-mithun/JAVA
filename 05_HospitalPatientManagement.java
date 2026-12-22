abstract class Patient {
    private final int patientId;
    protected String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Treatment Charge: " + calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {
    private int days;
    private double dailyCharge;

    Inpatient(int id, String name, int days, double dailyCharge) {
        super(id, name);
        this.days = days;
        this.dailyCharge = dailyCharge;
    }

    double calculateTreatmentCharge() {
        return days * dailyCharge;
    }
}

class Outpatient extends Patient {
    private double consultationFee;
    private double medicineCharge;

    Outpatient(int id, String name, double consultationFee, double medicineCharge) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    double calculateTreatmentCharge() {
        return consultationFee + medicineCharge;
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Patient p1 = new Inpatient(201, "Kumar", 4, 2000);
        Patient p2 = new Outpatient(202, "Meena", 500, 750);

        p1.displayRecord();
        System.out.println();
        p2.displayRecord();
    }
}
