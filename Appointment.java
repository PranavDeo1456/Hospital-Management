
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.SQLException;

public class Appointment {

    // Add Appointment
    public static void addAppointment(int patientId, int doctorId, String date) {

        String sql = "INSERT INTO Appointment "
                   + "(patient_id, doctor_id, appointment_date) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DbConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, patientId);
                ps.setInt(2, doctorId);
                ps.setDate(3, Date.valueOf(date));

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Appointment Added Successfully!");
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date! Enter date as YYYY-MM-DD.");

        } catch (SQLException e) {
            System.out.println("Error Adding Appointment: " + e.getMessage());
        }
    }

    // View Appointments
    public static void viewAppointments() {

        String sql = "SELECT a.appointment_id, "
                   + "p.patient_name, "
                   + "d.doctor_name, "
                   + "a.appointment_date "
                   + "FROM Appointment a "
                   + "JOIN Patient p ON a.patient_id = p.patient_id "
                   + "JOIN Doctor d ON a.doctor_id = d.doctor_id";

        try (Connection con = DbConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\n========== APPOINTMENT DETAILS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("-----------------------------------");
                    System.out.println("Appointment ID: "
                            + rs.getInt("appointment_id"));

                    System.out.println("Patient Name: "
                            + rs.getString("patient_name"));

                    System.out.println("Doctor Name: "
                            + rs.getString("doctor_name"));

                    System.out.println("Appointment Date: "
                            + rs.getDate("appointment_date"));
                }

                if (!found) {
                    System.out.println("No Appointments Found!");
                }

                System.out.println("-----------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error Viewing Appointments: " + e.getMessage());
        }
    }
}
