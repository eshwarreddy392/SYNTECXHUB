package HospitalPatientRecordSystem;
import java.sql.*;
import java.util.Scanner;

public class PatientCRUD {

    // ADD PATIENT
    public static void addPatient() {
        try (Connection con = DBConnection.getConnection();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Gender: ");
            String gender = sc.nextLine();

            System.out.print("Diagnosis: ");
            String diagnosis = sc.nextLine();

            System.out.print("Treatment: ");
            String treatment = sc.nextLine();

            String query = "INSERT INTO patients(name, age, gender, diagnosis, treatment) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, diagnosis);
            ps.setString(5, treatment);

            ps.executeUpdate();
            System.out.println("Patient Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // VIEW ALL PATIENTS
    public static void viewPatients() {
        try (Connection con = DBConnection.getConnection()) {

            String query = "SELECT * FROM patients";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | Age: " +
                    rs.getInt("age") + " | " +
                    rs.getString("gender") + "\nDiagnosis: " +
                    rs.getString("diagnosis") + "\nTreatment: " +
                    rs.getString("treatment") + "\n-------------------"
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // UPDATE MEDICAL HISTORY
    public static void updatePatient() {
        try (Connection con = DBConnection.getConnection();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("New Diagnosis: ");
            String diagnosis = sc.nextLine();

            System.out.print("New Treatment: ");
            String treatment = sc.nextLine();

            String query = "UPDATE patients SET diagnosis=?, treatment=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, diagnosis);
            ps.setString(2, treatment);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Updated Successfully!" : "Patient Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // SEARCH PATIENT BY ID
    public static void searchPatient() {
        try (Connection con = DBConnection.getConnection();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();

            String query = "SELECT * FROM patients WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Diagnosis: " + rs.getString("diagnosis"));
                System.out.println("Treatment: " + rs.getString("treatment"));
            } else {
                System.out.println("Patient Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // DELETE PATIENT
    public static void deletePatient() {
        try (Connection con = DBConnection.getConnection();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM patients WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Deleted!" : "Patient Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}