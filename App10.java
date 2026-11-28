
import java.sql.*;
import java.util.Scanner;
public class App10 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopping";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, "root", "root");
            System.out.println("connected successfully");
            PreparedStatement ps = con.prepareStatement("insert into orders values(?,?,?,?,?,?)");
            System.out.println("enter order id:");
            ps.setInt(1, sc.nextInt());
            System.out.println("enter customer name:");
            ps.setString(2, sc.next());
            System.out.println("enter product name:");
            ps.setString(3, sc.next());
            System.out.println("enter quantity:");
            ps.setInt(4, sc.nextInt());
            System.out.println("enter total amount:");
            ps.setDouble(5, sc.nextDouble());
            System.out.println("enter order status:");
            ps.setString(6, sc.next());
            ps.executeUpdate();
            System.out.println("order inserted successfully");
            PreparedStatement ps1 = con.prepareStatement("select * from orders");
            ResultSet rs = ps1.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getDouble(5)+" "+rs.getString(6));
            System.out.println("enter order id to search:");
            PreparedStatement ps2 = con.prepareStatement("select * from orders where order_id=?");
            ps2.setInt(1, sc.nextInt());
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next())
                System.out.println(rs2.getInt(1)+" "+rs2.getString(2)+" "+rs2.getString(3)+" "+rs2.getInt(4)+" "+rs2.getDouble(5)+" "+rs2.getString(6));
            else System.out.println("order id does not exist");
            System.out.println("enter customer name:");
            PreparedStatement ps3 = con.prepareStatement("select * from orders where customer_name=?");
            ps3.setString(1, sc.next());
            ResultSet rs3 = ps3.executeQuery();
            if (rs3.next()) {
                do {
                    System.out.println(rs3.getInt(1)+" "+rs3.getString(2)+" "+rs3.getString(3)+" "+rs3.getInt(4)+" "+rs3.getDouble(5)+" "+rs3.getString(6));
                } while (rs3.next());
            } else System.out.println("customer not found");
            System.out.println("enter order id to update status:");
            int id = sc.nextInt();
            System.out.println("enter new order status:");
            PreparedStatement ps4 = con.prepareStatement("update orders set order_status=? where order_id=?");
            ps4.setString(1, sc.next());
            ps4.setInt(2, id);
            if (ps4.executeUpdate() > 0)
                System.out.println("order status updated successfully");
            else System.out.println("order id does not exist");
            PreparedStatement ps5 = con.prepareStatement("select * from orders where order_status='Pending'");
            ResultSet rs4 = ps5.executeQuery();
            System.out.println("pending orders:");
            while (rs4.next())
                System.out.println(rs4.getInt(1)+" "+rs4.getString(2)+" "+rs4.getString(3)+" "+rs4.getInt(4)+" "+rs4.getDouble(5)+" "+rs4.getString(6));
            System.out.println("enter cancelled order id to delete:");
            PreparedStatement ps6 = con.prepareStatement("delete from orders where order_id=? and order_status='Cancelled'");
            ps6.setInt(1, sc.nextInt());
            if (ps6.executeUpdate() > 0)
                System.out.println("cancelled order deleted successfully");
            else System.out.println("cancelled order not found");
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
