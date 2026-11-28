import java.sql.*;
import java.util.Scanner;

public class App2{
    public static void main(String[] args) {
            String url="jdbc:mysql://localhost:3306/college2";
            String username="root";
            String password="root";
            Scanner sc=new Scanner(System.in);
            try {
                Connection con=DriverManager.getConnection(url,username,password);
                System.out.println("connected successfull");
                String query="insert into students2 values(?,?,?,?,?)";
                PreparedStatement ps=con.prepareStatement(query);
                int choice;
                do{
                System.out.println("Enter student id:");
                int student_id=sc.nextInt();
                System.out.println(("enter the students name:"));
                String student_name=sc.next();
                System.out.println("Enter the student age:");
                int age=sc.nextInt();
                System.out.println("Enter department:");
                String department=sc.next();
                System.out.println("enter the email:");
                String email=sc.next();
                ps.setInt(1,student_id);
                ps.setString(2,student_name);
                ps.setInt(3,age);
                ps.setString(4, department);
                ps.setString(5, email);
                ps.executeUpdate();
                System.out.println("student details successfully!");
                System.out.println("do you have to choice(1=yes,0=no)");
                choice=sc.nextInt();
                }
                while(choice==1);
                    con.close();
                    ps.close();
                

            } catch (Exception e) {
                System.out.println("connection failed !!!!!!!!");

            }
            sc.close();
    }
}