import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class TestApp{

	private static String url = "jdbc:oracle:thin:@localhost:1521:xe" , uname = "System",pswd = "HR";
	public static void main(String[] args) {
		
		try(Connection connect = DriverManager.getConnection(url,uname,pswd)){

			System.out.println("Connection Established Successfully..");
		}catch (SQLException e) {
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}