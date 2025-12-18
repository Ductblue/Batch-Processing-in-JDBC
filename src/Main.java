import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student";
        String username = "root";
        String password = "Shreyansh@1975";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);
            con.setAutoCommit(false);

            String query = "INSERT INTO employees(name, job_title, salary) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Job Title: ");
                String jobTitle = scanner.nextLine();

                System.out.print("Salary: ");
                double salary = scanner.nextDouble();
                scanner.nextLine();

                ps.setString(1, name);
                ps.setString(2, jobTitle);
                ps.setDouble(3, salary);
                ps.addBatch();

                System.out.print("Add more values (Y/N): ");
                if (scanner.nextLine().equalsIgnoreCase("N")) {
                    break;
                }
            }

            ps.executeBatch();
            con.commit();
            System.out.println("Batch Executed Successfully!");

            ps.close();
            con.close();
            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
