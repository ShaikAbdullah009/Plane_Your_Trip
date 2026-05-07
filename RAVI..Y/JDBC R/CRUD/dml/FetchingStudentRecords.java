import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.sql.DataSource;
import com.mysql.cj.jdbc.MysqlDataSource;
public class FetchingStudentRecords{

	private static String SELECT_QUERY = "SELECT SID,SNAME,DEPT FROM STUDENT";
	private static String URL = "jdbc:mysql://localhost:3306/ravi";
	private static String UNAME = "root";
	private static String PSWD = "0000";

	public static void main(String[] args) {

		DataSource ds = createDataSource();

		try(Connection connect = ds.getConnection();
	       PreparedStatement pst = connect.prepareStatement(SELECT_QUERY);
	       ResultSet rset = pst.executeQuery()){

	       	while (rset.next()) {
	       		
	       		System.out.println(rset.getInt(1)+"\t"+rset.getString(2)+"\t"+rset.getString(3));
	       	}
		}catch (SQLException e) {
			System.out.println("\n"+e.getMessage());
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static DataSource createDataSource(){

		MysqlDataSource msd = new MysqlDataSource();

		msd.setURL(URL);
		msd.setUser(UNAME);
		msd.setPassword(PSWD);

		return msd;
	}
}