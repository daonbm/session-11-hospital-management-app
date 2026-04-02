package presentation;

import model.Patient;
import service.PatientService;

import java.util.List;

// Menu con cho 1 mục quản lý
public class PatientPresentation {
    private static PatientService patientService;

    public PatientPresentation() {
        patientService = new PatientService();
    }

    public void displayPatients() {
        List<Patient> patients = patientService.getPatients();

        System.out.println("========== LIST OF PATIENTS ==========");
        System.out.printf("%-5s %-20s %-50s%n", "ID", "FULL_NAME", "AGE", "DIAGNOSIS");
        System.out.println("---------------------------------------------------------");

        for (Patient patient : patients) {
            System.out.printf(
                    "%-5d %-20s %-5d %-50s%n",
                    patient.getPatientId(),
                    patient.getFullName(),
                    patient.getAge(),
                    patient.getDiagnosis()
            );
        }

        System.out.println("==========================================================");
    }
}
