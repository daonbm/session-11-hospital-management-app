import presentation.PatientPresentation;

// Menu cha tổng quát, quản lý tất cả menu con
public class Application {

    public static void main(String[] args) {
        PatientPresentation patientPresentation = new PatientPresentation();
        patientPresentation.displayPatients();
    }
}
