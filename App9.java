
import java.sql.*;
import java.util.Scanner;
public class App9 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/library";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, "root", "root");
            System.out.println("connected successfully");
            PreparedStatement ps = con.prepareStatement("insert into books values(?,?,?,?,?)");
            System.out.println("enter book id:");
            ps.setInt(1, sc.nextInt());
            System.out.println("enter book name:");
            ps.setString(2, sc.next());
            System.out.println("enter author name:");
            ps.setString(3, sc.next());
            System.out.println("enter category:");
            ps.setString(4, sc.next());
            System.out.println("enter available copies:");
            ps.setInt(5, sc.nextInt());
            ps.executeUpdate();
            System.out.println("book inserted successfully");
            PreparedStatement ps1 = con.prepareStatement("select * from books");
            ResultSet rs = ps1.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
            System.out.println("enter book id to search:");
            PreparedStatement ps2 = con.prepareStatement("select * from books where book_id=?");
            ps2.setInt(1, sc.nextInt());
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next())
                System.out.println(rs2.getInt(1)+" "+rs2.getString(2)+" "+rs2.getString(3)+" "+rs2.getString(4)+" "+rs2.getInt(5));
            else System.out.println("book id does not exist");
            System.out.println("enter author name to search:");
            PreparedStatement ps3 = con.prepareStatement("select * from books where author=?");
            ps3.setString(1, sc.next());
            ResultSet rs3 = ps3.executeQuery();
            if (rs3.next()) {
                do {
                    System.out.println(rs3.getInt(1)+" "+rs3.getString(2)+" "+rs3.getString(3)+" "+rs3.getString(4)+" "+rs3.getInt(5));
                } while (rs3.next());
            } else System.out.println("author not found");
            System.out.println("enter category:");
            PreparedStatement ps4 = con.prepareStatement("select * from books where category=?");
            ps4.setString(1, sc.next());
            ResultSet rs4 = ps4.executeQuery();
            if (rs4.next()) {
                do {
                    System.out.println(rs4.getInt(1)+" "+rs4.getString(2)+" "+rs4.getString(3)+" "+rs4.getString(4)+" "+rs4.getInt(5));
                } while (rs4.next());
            } else System.out.println("category not found");
            System.out.println("enter book id to update copies:");
            int id = sc.nextInt();
            System.out.println("enter new available copies:");
            PreparedStatement ps5 = con.prepareStatement("update books set available_copies=? where book_id=?");
            ps5.setInt(1, sc.nextInt());
            ps5.setInt(2, id);
            if (ps5.executeUpdate() > 0)
                System.out.println("copies updated successfully");
            else System.out.println("book id does not exist");
            PreparedStatement ps6 = con.prepareStatement("select * from books where available_copies=0");
            ResultSet rs5 = ps6.executeQuery();
            System.out.println("books with zero available copies:");
            while (rs5.next())
                System.out.println(rs5.getInt(1)+" "+rs5.getString(2)+" "+rs5.getString(3)+" "+rs5.getString(4)+" "+rs5.getInt(5));
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
