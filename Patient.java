
import java.sql.*;
import java.util.Scanner;

public class Patient {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String usernameString = "root";
        String passwordString = "Data";

        try {

            // Step 1: Establish connection
            Connection con = DriverManager.getConnection(
                url, usernameString, passwordString
            );

            Scanner sc = new Scanner(System.in);

            // Step 2: Prepare SQL query
            String query = "INSERT INTO patient VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            // Step 3: Insert 5 patient records
            for (int i = 1; i <= 5; i++) {

                System.out.println("Enter Patient ID:");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.println("Enter Patient Name:");
                String nameString = sc.nextLine();

                System.out.println("Enter age:");
                int age = sc.nextInt();

                sc.nextLine();

                System.out.println("Enter contact:");
                String contact = sc.nextLine();

                ps.setInt(1, id);
                ps.setString(2, nameString);
                ps.setInt(3, age);
                ps.setString(4, contact);

                ps.executeUpdate();

                System.out.println("Patient inserted successfully");
            }

            // Step 4: Close resources
            ps.close();
            con.close();
            sc.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
}
