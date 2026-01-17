package jdbc;

import java.sql.*;
import java.util.Scanner;

public class demodelete {
	static final String URL="jdbc:mysql://localhost:3306/demo1";
    static final String USER="root";
    static final String PASS="vaishu";
    public static void main(String []args) {
    	 String sql="DELETE FROM student WHERE id=?";
    	 Scanner sc=new Scanner(System.in);
    	 int i;
    	 System.out.println("Enter id:");
    	 i=sc.nextInt();
    	 try(Connection con=DriverManager.getConnection(URL,USER,PASS); PreparedStatement ps=con.prepareStatement(sql)){
    		 ps.setInt(1,i);
    		 int deleted=ps.executeUpdate();
    		 System.out.println("Rows Deleted: "+deleted);
    	 }catch(SQLException e) {
    		 e.printStackTrace();
    	 }
    }
 }
