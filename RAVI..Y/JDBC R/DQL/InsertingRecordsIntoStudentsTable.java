import java.util.Scanner;
import java.util.InputMismatchException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class InsertingRecordsIntoStudentsTable{
	private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String UNAME = "HR";
	private static final String PSWD = "HR";
	private static final String INSERT_QUERY = "INSERT INTO STUDENTS(SID,SNAME,DEPT,PERCENTAGE)VALUES(?,?,?,?)";
	public static void main(String[] args) {
		try(Connection connect = DriverManager.getConnection(URL,UNAME,PSWD);
	        PreparedStatement pst = connect.prepareStatement(INSERT_QUERY);
	        Scanner sc = new Scanner(System.in)){

			while (true) {
				try{
					System.out.print("\nStudent ID   : ");
					int sid = sc.nextInt();

					System.out.print("\nStudent Name : ");
					String sname = sc.next();

					System.out.print("\nDepartment   : ");
					String dept = sc.next();

					System.out.print("\nPercentage   : ");
					float percentage = sc.nextFloat();

					pst.setInt(1,sid);
					pst.setString(2,sname);
					pst.setString(3,dept);
					pst.setFloat(4,percentage);

					pst.addBatch();

					System.out.print("\nDo you want to insert one more record [YES / NO]  : ");
					String option = sc.next();
					if(option.equalsIgnoreCase("no"))break;

				}catch (InputMismatchException e) {
					System.out.println("\nInvalid Input!!");
				}catch (Exception e) {
					e.printStackTrace();
				}
			}

			int insertedRecords[] = pst.executeBatch();
			System.out.println("\nNo.of records inserted : "+insertedRecords.length);

		}catch (SQLException e) {
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();			
		}
	}
}