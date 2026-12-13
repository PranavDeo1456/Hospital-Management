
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

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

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

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, contact);

        ps.executeUpdate();

        System.out.println("Patient Added Successfully!");
    }

    static void displayPatients() throws SQLException {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM Patient");

        while (rs.next()) {
            System.out.println(
                rs.getInt("patient_id") + " " +
                rs.getString("patient_name") + " " +
                rs.getInt("age") + " " +
                rs.getString("contact")
            );
        }
    }

    static void searchPatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM Patient WHERE patient_id=?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Name: " + rs.getString("patient_name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Contact: " + rs.getString("contact"));
        } else {
            System.out.println("Patient Not Found!");
        }
    }

    static void updatePatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Contact: ");
        String contact = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE Patient SET contact=? WHERE patient_id=?"
        );

        ps.setString(1, contact);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Updated Successfully!" : "Patient Not Found!");
    }

    static void deletePatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM Patient WHERE patient_id=?"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ? "Deleted Successfully!" : "Patient Not Found!");
    }

    static void addDoctor() throws SQLException {

        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO Doctor VALUES (?, ?, ?)"
        );

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, specialization);

        ps.executeUpdate();

        System.out.println("Doctor Added Successfully!");
    }

    static void searchDoctor() throws SQLException {

        sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM Doctor WHERE specialization=?"
        );

        ps.setString(1, specialization);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getInt("doctor_id") + " " +
                rs.getString("doctor_name") + " " +
                rs.getString("specialization")
            );
        }
    }

    static void bookAppointment() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int doctorId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO Appointment (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)"
        );

        ps.setInt(1, patientId);
        ps.setInt(2, doctorId);
        ps.setDate(3, Date.valueOf(date));

        ps.executeUpdate();

        System.out.println("Appointment Booked Successfully!");
    }

    static void displayAppointments() throws SQLException {

        String sql =
            "SELECT a.appointment_id, p.patient_name, " +
            "d.doctor_name, a.appointment_date " +
            "FROM Appointment a " +
            "JOIN Patient p ON a.patient_id=p.patient_id " +
            "JOIN Doctor d ON a.doctor_id=d.doctor_id";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                "Appointment: " + rs.getInt("appointment_id") +
                " | Patient: " + rs.getString("patient_name") +
                " | Doctor: " + rs.getString("doctor_name") +
                " | Date: " + rs.getDate("appointment_date")
            );
        }
    }

    static void countPatients() throws SQLException {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
            "SELECT COUNT(*) AS total FROM Patient"
        );

        if (rs.next()) {
            System.out.println("Total Patients: " + rs.getInt("total"));
        }
    }
}
