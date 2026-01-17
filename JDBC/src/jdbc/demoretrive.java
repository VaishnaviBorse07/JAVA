package jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class demoretrive {
	static final String URL="jdbc:mysql://localhost:3306/demo1";
    static final String USER="root";
    static final String PASS="vaishu";
    public static void main(String []args) {
    	 String sql="SELECT * FROM student";
    	 try(Connection con=DriverManager.getConnection(URL,USER,PASS); Statement st=con.createStatement();ResultSet rs=st.executeQuery(sql)){
    		 while(rs.next()) {
    			 System.out.printf("id=%d name=%s marks=%d%n",rs.getInt("id"),rs.getString("name"),rs.getInt("marks"));
    			 
    		 }
    	 }
    	 catch(SQLException e) {
    		 e.printStackTrace();
    	 }
    }
}
