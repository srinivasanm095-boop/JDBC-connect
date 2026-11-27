import java.sql.*;
import java.util.Scanner;
public class App1 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/stud_db";
        String username = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected successfully");
            String query = "insert into students values(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            int choice;
            do {
                System.out.println("Enter Student ID:");
                int id = sc.nextInt();
                System.out.println("Enter Student Name:");
                String name = sc.next();
                System.out.println("Enter Department:");
                String dept = sc.next();
                System.out.println("Enter Age:");
                int age = sc.nextInt();
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, dept);
                ps.setInt(4, age);
                ps.executeUpdate();
                System.out.println("Student inserted successfully");
                System.out.println("Do you want to continue? (1 = Yes, 0 = No)");
                choice = sc.nextInt();
            } while (choice == 1);
            con.close();
            ps.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}