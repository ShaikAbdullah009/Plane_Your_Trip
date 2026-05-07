import java.util.Scanner;
import java.util.InputMismatchException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class InsertingRecordsIntoSyndicateBank{

	private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String USER = "Ravi";
	private static final String PSWD = "Venkat";

	private static String INSERT_QUERY = "INSERT INTO SYNDICATE_BANK VALUES(?,?,?,?,?,?,?)";

	public static void main(String[] args) {
		
		try(Connection connect = DriverManager.getConnection(URL,USER,PSWD);
	        PreparedStatement pst = connect.prepareStatement(INSERT_QUERY);
	        Scanner sc = new Scanner(System.in)){

			while (true) {
				
				try{

					System.out.print("\nEnter Account Number       :: ");
					int acntno = sc.nextInt();

					System.out.print("\nEnter Account Holder Name  :: ");
					String name = sc.next();

					System.out.print("\nGender [M(male) / F(female) / O(others)] :: ");
					char gender = sc.next().charAt(0);

					System.out.print("\nEnter Bank Balance         :: ");
					double bal = sc.nextDouble();

					System.out.print("\nEnter Phone Number         :: ");
					long phno = sc.nextLong();

					System.out.print("\nEnter Aadhar Number         :: ");
					long aadhar = sc.nextLong();

					System.out.print("\nEnter the Address           :: ");
					String address = sc.next();

					pst.setInt(1,acntno);
					pst.setString(2,name);
					pst.setString(3,String.valueOf(gender));
					pst.setDouble(4,bal);
					pst.setLong(5,phno);
					pst.setLong(6,aadhar);
					pst.setString(7,address);

					pst.addBatch();

					System.out.print("\nDo you want to insert one more record [YES / NO] :: ");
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
			System.out.println("\nno.of records inserted :: "+insertedRecords.length);
		}catch (SQLException e) {
				System.out.println("\nException Occured :: "+e.getMessage());
			
		}catch (Exception e) {
			System.out.println("\nException Occured :: "+e.getMessage());
			
		}
	}
}