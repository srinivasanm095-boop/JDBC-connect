import java.sql.*;

public class App {
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/stud_db";
        String username="root";
        String password="root";
        try {
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("connected successfully");
            String query="insert into students values(?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,102);
            ps.setString(2,"padma");
            ps.setString(3,"ece");
            ps.setInt(4,21);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error passes!!!!!!!!!!!");
        }
    }
    
}
