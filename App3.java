import java.sql.*;
import java.util.Scanner;

public class App3 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connected successfully");

            String query = "insert into employees values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("enter the id:");
            int id = sc.nextInt();

            System.out.println("enter the name:");
            String name = sc.next();

            System.out.println("enter the designation:");
            String designation = sc.next();

            System.out.println("enter salary:");
            double salary = sc.nextDouble();

            System.out.println("enter department:");
            String department = sc.next();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setDouble(4, salary);
            ps.setString(5, department);

            ps.executeUpdate();
            System.out.println("inserted successfully");

            String query1 = "select * from employees";
            PreparedStatement ps1 = con.prepareStatement(query1);
            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                        rs.getString(3) + " " + rs.getDouble(4) + " " + rs.getString(5));
            }

            System.out.println("enter employee id to search:");
            int search = sc.nextInt();

            String query2 = "select employee_name, designation, salary from employees where employee_id=?";
            PreparedStatement ps2 = con.prepareStatement(query2);
            ps2.setInt(1, search);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println(rs2.getString(1));
                System.out.println(rs2.getString(2));
                System.out.println(rs2.getDouble(3));
            } else {
                System.out.println("employee id does not exist");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}