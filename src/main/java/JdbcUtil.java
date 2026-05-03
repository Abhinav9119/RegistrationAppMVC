import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcUtil {

	static {
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		}
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		System.out.println("Driver loaded successfully....");
		
	}
	
	public static Connection getDBConnection() throws SQLException
	{
		String url = "jdbc:mysql://localhost:3306/jdbc_practice";
		String userName = "root";
		String password = "ABHINAV";
		return DriverManager.getConnection(url,userName,password);
	}
	
	public static void closeResource (Connection connect, Statement stmt) throws SQLException
	{	
		if (connect!=null)
			connect.close();
		if(stmt!=null)
			stmt.close();
	}	
}
