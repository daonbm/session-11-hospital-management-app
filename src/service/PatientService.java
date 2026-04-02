package service;

import dao.PatientDao;
import model.Patient;

import java.util.List;
import java.util.Optional;

public class PatientService {

    private PatientDao patientDao = new PatientDao();

    public List<Patient> getPatients() {
        List<Patient> patients = patientDao.findPatients();
        if (Optional.ofNullable(patients).isEmpty()) {
            System.out.println("List of patients empty!");
        }
        return patientDao.findPatients();
    }
}
