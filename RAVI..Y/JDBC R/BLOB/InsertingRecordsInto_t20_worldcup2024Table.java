import java.util.Scanner;
import java.util.InputMismatchException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class InsertingRecordsInto_t20_worldcup2024Table{

	private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String UNAME = "Ravi";
	private static final String PSWD = "Venkat";

	private static String INSERT_QUERY = "INSERT INTO T20_WORLDCUP2024(PLAYERID,PLAYERNAME,BATTING_OR_BOWLING,AGE)VALUES(?,?,?,?)";
	public static void main(String[] args) {
		
		try(Connection connect = DriverManager.getConnection(URL,UNAME,PSWD);
	        PreparedStatement pst = connect.prepareStatement(INSERT_QUERY);
	        Scanner sc = new Scanner(System.in)){

			while (true) {
				try{

					System.out.print("\nPlayer ID         :: ");
					int pid = sc.nextInt();

					System.out.print("\nPlayer Name       :: ");
					String pname = sc.next();

					System.out.print("\nBat / Bowl / Both :: ");
					String bbb = sc.next();

					System.out.print("\nAge               :: ");
					int age = sc.nextInt();

					pst.setInt(1,pid);
					pst.setString(2,pname);
					pst.setString(3,bbb);
					pst.setInt(4,age);

					pst.addBatch();

					System.out.print("\nDo you want to inser one more record [YES / NO] :: ");
					String option = sc.next();

					if(option.equalsIgnoreCase("no"))break;

			}catch (InputMismatchException e) {
				e.printStackTrace();
				break;
			}catch (SQLException e) {
				e.printStackTrace();
				break;
			}catch (Exception e) {
				e.printStackTrace();
				break;
			}
			}
			int insertedRecords[] = pst.executeBatch();
			System.out.println("\nno.of records inserted :: "+insertedRecords.length);
		}catch (SQLException e) {
			e.printStackTrace();
		}catch (InputMismatchException e) {
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}