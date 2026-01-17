package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class demoinsert {
	static final String URL="jdbc:mysql://localhost:3306/demo1";
    static final String USER="root";
    static final String PASS="vaishu";
    public static void main(String []args) {
 	     Scanner sc=new Scanner(System.in);
 	     int m,i;
 	     String n1;
 	     System.out.println("Enter ID:");
 	     i=sc.nextInt();
 	     System.out.println("Enter name:");
	     n1=sc.next();
	     System.out.println("Enter marks:");
 	     m=sc.nextInt();
 	     String sql="INSERT INTO student(id,name,marks) VALUES(?,?,?)";
 	     try(Connection con=DriverManager.getConnection(URL,USER,PASS); PreparedStatement ps=con.prepareStatement(sql)){
 	    	 ps.setInt(1, i);
 	    	 ps.setString(2, n1);
 	    	 ps.setInt(3, m);
 	    	 int rows=ps.executeUpdate();
 	    	 System.out.println("Inserted rows:"+rows);
 	     }
 	     catch(SQLException e) {
 	    	 e.printStackTrace();
 	     }
 	     
    }
}
