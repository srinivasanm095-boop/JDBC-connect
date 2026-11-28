
import java.sql.*;
import java.util.Scanner;
public class App11 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/hospital";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, "root", "root");
            System.out.println("connected successfully");
            PreparedStatement ps = con.prepareStatement("insert into patients values(?,?,?,?,?)");
            System.out.println("enter patient id:");
            ps.setInt(1, sc.nextInt());
            System.out.println("enter patient name:");
            ps.setString(2, sc.next());
            System.out.println("enter age:");
            ps.setInt(3, sc.nextInt());
            System.out.println("enter disease:");
            ps.setString(4, sc.next());
            System.out.println("enter doctor name:");
            ps.setString(5, sc.next());
            ps.executeUpdate();
            System.out.println("patient registered successfully");
            PreparedStatement ps1 = con.prepareStatement("select * from patients");
            ResultSet rs = ps1.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4)+" "+rs.getString(5));
            System.out.println("enter patient id to search:");
            PreparedStatement ps2 = con.prepareStatement("select * from patients where patient_id=?");
            ps2.setInt(1, sc.nextInt());
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next())
                System.out.println(rs2.getInt(1)+" "+rs2.getString(2)+" "+rs2.getInt(3)+" "+rs2.getString(4)+" "+rs2.getString(5));
            else System.out.println("patient id does not exist");
            System.out.println("enter disease name:");
            PreparedStatement ps3 = con.prepareStatement("select * from patients where disease=?");
            ps3.setString(1, sc.next());
            ResultSet rs3 = ps3.executeQuery();
            if (rs3.next()) {
                do {
                    System.out.println(rs3.getInt(1)+" "+rs3.getString(2)+" "+rs3.getInt(3)+" "+rs3.getString(4)+" "+rs3.getString(5));
                } while (rs3.next());
            } else System.out.println("disease not found");
            System.out.println("enter patient id to update doctor:");
            int id = sc.nextInt();
            System.out.println("enter new doctor name:");
            PreparedStatement ps4 = con.prepareStatement("update patients set doctor_name=? where patient_id=?");
            ps4.setString(1, sc.next());
            ps4.setInt(2, id);
            if (ps4.executeUpdate() > 0)
                System.out.println("doctor updated successfully");
            else System.out.println("patient id does not exist");
            System.out.println("enter patient id to delete:");
            PreparedStatement ps5 = con.prepareStatement("delete from patients where patient_id=?");
            ps5.setInt(1, sc.nextInt());
            if (ps5.executeUpdate() > 0)
                System.out.println("patient deleted successfully");
            else System.out.println("patient id does not exist");
            System.out.println("enter doctor name:");
            PreparedStatement ps6 = con.prepareStatement("select * from patients where doctor_name=?");
            ps6.setString(1, sc.next());
            ResultSet rs4 = ps6.executeQuery();
            if (rs4.next()) {
                do {
                    System.out.println(rs4.getInt(1)+" "+rs4.getString(2)+" "+rs4.getInt(3)+" "+rs4.getString(4)+" "+rs4.getString(5));
                } while (rs4.next());
            } else System.out.println("doctor has no patients");
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
