import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Model {

	private String name;
	private String upassword;
	private String emailId;
	private String ucity;
	private Connection connect;
	private int row;
	private PreparedStatement pstmt;
	
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUpassword() {
		return upassword;
	}
	public void setUpassword(String upassword) {
		this.upassword = upassword;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getUcity() {
		return ucity;
	}
	public void setUcity(String ucity) {
		this.ucity = ucity;
	}
	public Connection getConnect() {
		return connect;
	}
	public void setConnect(Connection connect) {
		this.connect = connect;
	}
	public int getRow() {
		return row;
	}
	public void setRow(int row) {
		this.row = row;
	}
	public PreparedStatement getPstmt() {
		return pstmt;
	}
	public void setPstmt(PreparedStatement pstmt) {
		this.pstmt = pstmt;
	}
	
	
	public int register() {
		try {
			connect = JdbcUtil.getDBConnection();
			String sql = "INSERT INTO personinfo (uname,email,upassword,ucity) values(?,?,?,?)";
			pstmt = connect.prepareStatement(sql);
			pstmt.setString(1,name);
			pstmt.setString(2,emailId);
			pstmt.setString(3,upassword);
			pstmt.setString(4,ucity);			
			row =pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return row;
	}
	
}
