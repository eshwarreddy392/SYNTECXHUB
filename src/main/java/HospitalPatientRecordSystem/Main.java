package HospitalPatientRecordSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        if (!Login.authenticate()) {
            System.out.println("Invalid Login! Access Denied.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Hospital Patient Record System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Update Patient Record");
            System.out.println("4. Search Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> PatientCRUD.addPatient();
                case 2 -> PatientCRUD.viewPatients();
                case 3 -> PatientCRUD.updatePatient();
                case 4 -> PatientCRUD.searchPatient();
                case 5 -> PatientCRUD.deletePatient();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
   
 
}
