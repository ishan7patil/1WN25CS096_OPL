import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
        System.out.println();
    }
}

public class HospitalPatientRecordsSystem {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        PatientRecord<String, String> p1 =
            new PatientRecord<String, String>();

        PatientRecord<String, String> p2 =
            new PatientRecord<String, String>();

        System.out.println("Enter details of Patient 1");

        System.out.print("Enter Alphanumeric Patient ID: ");
        String id1 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor1 = br.readLine();

        p1.addRecord(id1, doctor1);

        System.out.println("\n--- Patient Records ---");

        System.out.println("Patient 1:");
        p1.displayRecord();
        
        System.out.println("\nIshan L. Patil\n1WN25CS096");
    }
}
