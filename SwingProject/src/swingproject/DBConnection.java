package swingproject;
import java.sql.*;
public class DBConnection {
   public static Connection getConnection() {
	   try {
		   return DriverManager.getConnection(
				   "jdbc:mysql://localhost:3306/db_emp2",
				   "root",
				   "vaishu");
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	   return null;
   }
}
