import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class FetchingSyndicate_BankDetails{

	private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String UNAME = "Ravi";
	private static final String PSWD = "Venkat";
	private static final String SELECT_QUERY = "SELECT ACNTNO,ACCOUNT_HOLDER_NAME,GENDER,BALANCE,PHNO,ADDRESS FROM SYNDICATE_BANK";

	public static void main(String[] args) {
		
		try(Connection connect = DriverManager.getConnection(URL,UNAME,PSWD);
	        PreparedStatement pst = connect.prepareStatement(SELECT_QUERY);
	        ResultSet rset = pst.executeQuery()){

			System.out.println("\nACNTNO\tACCOUNT_HOLDER_NAME\tGENDER\tBALANCE\tPHNO\tADDRESS");
			System.out.println("~~~~~~~~~~\t~~~~~~~~~~~~~~~~~~\t~~~\t~~~~~~~~~~~~\t~~~~~~~~~~~\t~~~~~~~~~");
			while (rset.next() == true) {
				
				System.out.println(rset.getInt(1)+"\t"+rset.getString(2)+"\t"+rset.getString(3)+"\t"+rset.getDouble(4)+"\t"+rset.getLong(5)+"\t"+rset.getString(6));
			}
		}catch (SQLException e) {
			System.out.println("\nSQLException Occured :: "+e.getMessage());
		}catch (Exception e) {
			System.out.println("\nException Occured :: "+e.getMessage());
		}
	}
}