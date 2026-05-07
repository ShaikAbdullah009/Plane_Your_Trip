import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.InputMismatchException;
import java.sql.SQLException;
import javax.sql.DataSource;
import com.mysql.cj.jdbc.MysqlDataSource;
public class CreateStudentTableAndInsertRecords{

	private static String INSERT_QUERY = "INSERT INTO STUDENT(SNAME,DEPT)VALUES(?,?)";
	private static String URL = "jdbc:mysql://localhost:3306/ravi";
	private static String UNAME = "root";
	private static String PSWD = "0000";

	public static void main(String[] args) {

		DataSource ds = createDataSource();

		try(Connection connect = ds.getConnection();
	       PreparedStatement pst = connect.prepareStatement(INSERT_QUERY);
	      Scanner sc = new Scanner(System.in)){

	             while (true) {
						
						System.out.print("\nEnter Student Name : ");
						String sname = sc.nextLine();

						System.out.print("\nEnter the Department [AEC / ACET] : ");
						String dept = sc.nextLine();

						pst.setString(1,sname);
						pst.setString(2,dept);

						pst.addBatch();

						System.out.print("Do you want to insert one more record [ YES / NO ] : ");
						String choice = sc.nextLine();
						if(choice.equalsIgnoreCase("no"))break;
					}

					int records[] = pst.executeBatch();
					System.out.println("\nno.of records inserted : "+records.length);


		}catch (InputMismatchException e) {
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