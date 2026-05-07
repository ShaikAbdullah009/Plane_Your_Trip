import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class MovingSyndicateBankUsersToCanaraBank{

	private static String oracle_url = "jdbc:oracle:thin:@localhost:1521:xe", ouser = "HR" , opswd = "HR";
	private static String mysql_url = "jdbc:mysql://localhost:3306/ravi" ,muser = "root" , mpswd = "0000";
	private static String SELECT_QUERY = "SELECT ACNT_NO,USER_NAME,BALANCE,PHNO FROM SYNDICATE_BANK";
	private static String INSERT_QUERY = "INSERT INTO CANARA_BANK(ACNT_NO,USER_NAME,BALANCE,PHNO)VALUES(?,?,?,?)";

	public static void main(String[] args) {
		
		try(Connection connect1 = DriverManager.getConnection(oracle_url,ouser,opswd);
			Connection connect2 = DriverManager.getConnection(mysql_url,muser,mpswd);
	        Statement stmnt = connect1.createStatement();
	        ResultSet rset = stmnt.executeQuery(SELECT_QUERY);
	        PreparedStatement pst = connect2.prepareStatement(INSERT_QUERY)){

	       	while (rset.next()) {
	       		
	       		pst.setInt(1,rset.getInt(1));
	       		pst.setString(2,rset.getString(2));
	       		pst.setDouble(3,rset.getDouble(3));
	       		pst.setLong(4,rset.getLong(4));

	       		pst.addBatch();

	       	}

	       	int movedRecords[] = pst.executeBatch();
	       	System.out.println("\nno.of records moved : "+movedRecords.length);

		}catch (SQLException e) {
			System.out.println("\nSQLException Occured :: "+e.getMessage());
		}catch (Exception e) {
			System.out.println("\nException Occured :: "+e.getMessage());
		}
	}
}