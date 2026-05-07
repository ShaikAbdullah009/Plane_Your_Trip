import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class TrasferringMcaStundetsDetailsToMYSQLDB{

	private static final String ORACLEURL = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String ORACLE_USERNAME = "Ravi";
	private static final String ORACLE_PASSWORD = "Venkat";
	private static final String MYSQLURL = "jdbc:mysql://localhost:3306/ravi";
	private static final String MYSQLUSER = "root";
	private static final String MYSQLPASSWORD = "0000";

	private static final String SELECT_QUERY = "SELECT SID,STUDENT_NAME,GENDER,DEPARTMENT,PHNO,PURSUING_YEAR,PERCENTAGE,BACKLOGS FROM STUDENTS WHERE DEPARTMENT = 'Mca'";
	private static final String INSERT_QUERY = "INSERT INTO MCA_STUDENTS(SID,STUDENT_NAME,GENDER,DEPARTMENT,PHNO,PURSUING_YEAR,PERCENTAGE,BACKLOGS)VALUES(?,?,?,?,?,?,?,?)";

	public static void main(String[] args) {		

		try(Connection oracle_connection = DriverManager.getConnection(ORACLEURL,ORACLE_USERNAME,ORACLE_PASSWORD);
	        Connection mysql_connection = DriverManager.getConnection(MYSQLURL,MYSQLUSER,MYSQLPASSWORD);
	        Statement stmnt = oracle_connection.createStatement();
	        ResultSet rset = stmnt.executeQuery(SELECT_QUERY);
	        PreparedStatement pst = mysql_connection.prepareStatement(INSERT_QUERY)){

			while (rset.next() == true) {
				
				pst.setInt(1,rset.getInt(1));
				pst.setString(2,rset.getString(2));
				pst.setString(3,rset.getString(3));
				pst.setString(4,rset.getString(4));
				pst.setLong(5,rset.getLong(5));
				pst.setInt(6,rset.getInt(6));
				pst.setFloat(7,rset.getFloat(7));
				pst.setInt(8,rset.getInt(8));

				pst.addBatch();
			}

			int transfferdRecords[] = pst.executeBatch();
			System.out.println("\nNumber of mca students moved to MYSQL DB :: "+transfferdRecords.length);

		}catch (SQLException e) {
			System.out.println("\nSQLException Occured :: "+e.getMessage());
		}catch (Exception e) {
			System.out.println("\nException Occured :: "+e.getMessage());
		}
	}
}