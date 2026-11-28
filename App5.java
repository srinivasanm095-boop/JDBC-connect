import java.sql.*;
import java.util.Scanner;

public class App5 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shop";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connected successfully");

            String query = "insert into customers values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("enter customer id:");
            int id = sc.nextInt();

            System.out.println("enter customer name:");
            String name = sc.next();

            System.out.println("enter email:");
            String email = sc.next();

            System.out.println("enter phone:");
            String phone = sc.next();

            System.out.println("enter city:");
            String city = sc.next();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, city);

            ps.executeUpdate();
            System.out.println("customer registered successfully");

            String query1 = "select * from customers";
            PreparedStatement ps1 = con.prepareStatement(query1);
            ResultSet rs = ps1.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                        rs.getString(3) + " " + rs.getString(4) + " " + rs.getString(5));
            }

            System.out.println("enter customer id to search:");
            int search = sc.nextInt();

            String query2 = "select * from customers where customer_id=?";
            PreparedStatement ps2 = con.prepareStatement(query2);
            ps2.setInt(1, search);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println(rs2.getInt(1) + " " + rs2.getString(2) + " " +
                        rs2.getString(3) + " " + rs2.getString(4) + " " + rs2.getString(5));
            } else {
                System.out.println("customer id does not exist");
            }

            System.out.println("enter phone number to search:");
            String searchPhone = sc.next();

            String query3 = "select * from customers where phone=?";
            PreparedStatement ps3 = con.prepareStatement(query3);
            ps3.setString(1, searchPhone);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                System.out.println(rs3.getInt(1) + " " + rs3.getString(2) + " " +
                        rs3.getString(3) + " " + rs3.getString(4) + " " + rs3.getString(5));
            } else {
                System.out.println("customer phone number does not exist");
            }

            System.out.println("enter city to search:");
            String searchCity = sc.next();

            String query4 = "select * from customers where city=?";
            PreparedStatement ps4 = con.prepareStatement(query4);
            ps4.setString(1, searchCity);

            ResultSet rs4 = ps4.executeQuery();

            if (rs4.next()) {
                do {
                    System.out.println(rs4.getInt(1) + " " + rs4.getString(2) + " " +
                            rs4.getString(3) + " " + rs4.getString(4) + " " + rs4.getString(5));
                } while (rs4.next());
            } else {
                System.out.println("no customers found in this city");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}