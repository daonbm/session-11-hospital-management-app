package dao; // Data Access Object

import connection.DatabaseConnection;
import model.Patient;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PatientDao {
    private List<Patient> patients;

    public List<Patient> findPatients() {
        patients = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DatabaseConnection.getConnection();
            String query = "SELECT * FROM patients;";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                Patient patient = new Patient();
                patient.setPatientId(resultSet.getInt("patient_id"));
                patient.setFullName(resultSet.getString("full_name"));
                patient.setAge(resultSet.getInt("age"));
                patient.setDiagnosis(resultSet.getString("diagnosis"));
                patients.add(patient);
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return patients;
    }
}
