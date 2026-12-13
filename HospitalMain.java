	
import java.sql.*;
import java.util.Scanner;

public class HospitalMain {

    static Scanner sc = new Scanner(System.in);
    static Connection con;

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db",
                "root",
                "Data"
            );

            con.setAutoCommit(true);

            System.out.println("Hospital Database Connected!");

            int choice;

            do {
                System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Patient");
                System.out.println("2. Display Patients");
                System.out.println("3. Search Patient");
                System.out.println("4. Update Patient Contact");
                System.out.println("5. Delete Patient");
                System.out.println("6. Add Doctor");
                System.out.println("7. Search Doctor by Specialization");
                System.out.println("8. Book Appointment");
                System.out.println("9. Display Appointments");
                System.out.println("10. Count Patients");
                System.out.println("0. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addPatient();
                        break;

                    case 2:
                        displayPatients();
                        break;

                    case 3:
                        searchPatient();
                        break;

                    case 4:
                        updatePatient();
                        break;

                    case 5:
                        deletePatient();
                        break;

                    case 6:
                        addDoctor();
                        break;

                    case 7:
                        searchDoctor();
                        break;

                    case 8:
                        bookAppointment();
                        break;

                    case 9:
                        displayAppointments();
                        break;

                    case 10:
                        countPatients();
                        break;

                    case 0:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 0);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 1. ADD PATIENT
    static void addPatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        String sql = "INSERT INTO Patient VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, contact);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Added Successfully!");
                System.out.println("Rows inserted: " + rows);
            } else {
                System.out.println("Patient Not Added!");
            }
        }
    }

    // 2. DISPLAY PATIENTS
    static void displayPatients() throws SQLException {

        String sql = "SELECT * FROM Patient";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n----- PATIENT DETAILS -----");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("patient_id") + " " +
                    rs.getString("patient_name") + " " +
                    rs.getInt("age") + " " +
                    rs.getString("contact")
                );
            }
        }
    }

    // 3. SEARCH PATIENT
    static void searchPatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        String sql = "SELECT * FROM Patient WHERE patient_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("Name: " + rs.getString("patient_name"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Contact: " + rs.getString("contact"));
                } else {
                    System.out.println("Patient Not Found!");
                }
            }
        }
    }

    // 4. UPDATE PATIENT CONTACT
    static void updatePatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Contact: ");
        String contact = sc.nextLine();

        String sql = "UPDATE Patient SET contact=? WHERE patient_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, contact);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(
                rows > 0 ? "Updated Successfully!" : "Patient Not Found!"
            );
        }
    }

    // 5. DELETE PATIENT
    static void deletePatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM Patient WHERE patient_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(
                rows > 0 ? "Deleted Successfully!" : "Patient Not Found!"
            );
        }
    }

    // 6. ADD DOCTOR
    static void addDoctor() throws SQLException {

        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        String sql = "INSERT INTO Doctor VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, specialization);

            ps.executeUpdate();

            System.out.println("Doctor Added Successfully!");
        }
    }

    // 7. SEARCH DOCTOR BY SPECIALIZATION
    static void searchDoctor() throws SQLException {

        sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        String sql = "SELECT * FROM Doctor WHERE specialization=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, specialization);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println(
                        rs.getInt("doctor_id") + " " +
                        rs.getString("doctor_name") + " " +
                        rs.getString("specialization")
                    );
                }

                if (!found) {
                    System.out.println("Doctor Not Found!");
                }
            }
        }
    }

    // 8. BOOK APPOINTMENT
    static void bookAppointment() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int doctorId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        String sql =
            "INSERT INTO Appointment " +
            "(patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setDate(3, Date.valueOf(date));

            ps.executeUpdate();

            System.out.println("Appointment Booked Successfully!");
        }
    }

    // 9. DISPLAY APPOINTMENTS
    static void displayAppointments() throws SQLException {

        String sql =
            "SELECT a.appointment_id, p.patient_name, " +
            "d.doctor_name, a.appointment_date " +
            "FROM Appointment a " +
            "JOIN Patient p ON a.patient_id=p.patient_id " +
            "JOIN Doctor d ON a.doctor_id=d.doctor_id";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n----- APPOINTMENT DETAILS -----");

            while (rs.next()) {
                System.out.println(
                    "Appointment: " + rs.getInt("appointment_id") +
                    " | Patient: " + rs.getString("patient_name") +
                    " | Doctor: " + rs.getString("doctor_name") +
                    " | Date: " + rs.getDate("appointment_date")
                );
            }
        }
    }

    // 10. COUNT PATIENTS
    static void countPatients() throws SQLException {

        String sql = "SELECT COUNT(*) AS total FROM Patient";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("Total Patients: " + rs.getInt("total"));
            }
        }
    }
}
