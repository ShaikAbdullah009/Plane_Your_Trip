import java.util.Scanner;
import java.util.InputMismatchException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class InsertingRecordsIntoSyndicateBank{
	private static String url = "jdbc:oracle:thin:@localhost:1521:xe" , uname = "HR" , pswd = "HR";
	private static String INSERT_QUERY = "INSERT INTO SYNDICATE_BANK(ACNT_NO,USER_NAME,BALANCE,PHNO)VALUES(?,?,?,?)";
	public static void main(String[] args) {
		
	try(Connection connect = DriverManager.getConnection(url,uname,pswd);
        PreparedStatement pst = connect.prepareStatement(INSERT_QUERY);
        Scanner sc = new Scanner(System.in)){

		while (true) {
			try{
			System.out.print("\nEnter the Account Number      :: ");
			long account_number = sc.nextLong();

			System.out.print("\nEnter the Account Holder Name :: ");
			String account_holder = sc.next();

			System.out.print("\nEnter the Bank Balance        :: ");
			double bank_balance = sc.nextDouble();

			System.out.print("\nEnter the Phone number        :: ");
			long phno = sc.nextLong();

			pst.setLong(1,account_number);
			pst.setString(2,account_holder);
			pst.setDouble(3,bank_balance);
			pst.setLong(4,phno);

			pst.addBatch();

			System.out.print("\nDo you want to insert one more record [YES / NO ] :: ");
			String option = sc.next();
			if(option.equalsIgnoreCase("no"))break;

		}catch (SQLException e) {
			System.out.println("\nSQLException Occured :: "+e.getMessage());
			break;
		}catch (Exception e) {
			System.out.println("\nException Occured :: "+e.getMessage());
			break;
		}

		}

		int insertedRecords[] = pst.executeBatch();
		System.out.println("\nNo.of records inserted :: "+insertedRecords.length);
	}catch (SQLException e) {
		System.out.println("\nSQLException Occured :: "+e.getMessage());
	}catch (InputMismatchException e) {
		System.out.println("\nInputMismatchException Occured :: "+e.getMessage());
	}catch (Exception e) {
		System.out.println("\nException Occured :: "+e.getMessage());
	}
	}
}