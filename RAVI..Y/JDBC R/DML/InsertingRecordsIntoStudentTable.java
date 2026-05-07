import java.util.Scanner;
import java.util.InputMismatchException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class InsertingRecordsIntoStudentTable{

	private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	private static final String UNAME = "Ravi";
	private static final String PSWD = "Venkat";
	private static final String INSERT_QUERY = "INSERT INTO STUDENTS(SID,STUDENT_NAME,GENDER,DEPARTMENT,PHNO,PURSUING_YEAR,PERCENTAGE,BACKLOGS)VALUES(?,?,?,?,?,?,?,?)";

	public static void main(String[] args) {
		
		try(Connection connect = DriverManager.getConnection(URL,UNAME,PSWD);
	        PreparedStatement pst = connect.prepareStatement(INSERT_QUERY);
	        Scanner sc = new Scanner(System.in)){

			while (true) {

				try{
					System.out.print("\nStudent ID      : ");
				    int sid = sc.nextInt();
				    sc.nextLine();

				    System.out.print("\nStudent Name    : ");
				    String sname = sc.nextLine();

				   System.out.print("\nGender[ M (male) / F (female) / O (others) ]   : ");
				   char gender = sc.next().charAt(0);
				   sc.nextLine();

				   System.out.print("\nDepartment      : ");
				   String dept = sc.nextLine(); 

				   System.out.print("\nPhone Number    : ");
				   long phno = sc.nextLong();
				   sc.nextLine();

				  System.out.print("\nPursuing Year   : ");
				  int pursuing_year = sc.nextInt();
				  sc.nextLine();

				  System.out.print("\nPercentage      : ");
				  float percentage = sc.nextFloat();
				  sc.nextLine();

				  System.out.print("\nBacklogs        : ");
				  int backlogs = sc.nextInt();
				  sc.nextLine();

				  pst.setInt(1,sid);
				  pst.setString(2,sname);
				  pst.setString(3,String.valueOf(gender));
				  pst.setString(4,dept);
				  pst.setLong(5,phno);
				  pst.setInt(6,pursuing_year);
				  pst.setFloat(7,percentage);
				  pst.setInt(8,backlogs);

				  pst.addBatch();

				  System.out.print("\nDo you want to insert one more record [YES / NO] :: ");
				  String option = sc.next();

				  if(option.equalsIgnoreCase("no"))break;
				  sc.nextLine();


				}catch (InputMismatchException e) {
					System.out.println("\nInputMismatchException Occured : "+e.getMessage());
					sc.nextLine();
					//break;
				}catch (SQLException e) {
					System.out.println("\nSQLException Occured : "+e.getMessage());
					break;
				}catch (Exception e) {
					System.out.println("\nException Occured : "+e.getMessage());
					break;
				}
			}

			int insertedRecords[] = pst.executeBatch();
			System.out.println("\nNumber Of Records Insertd : "+insertedRecords.length);

		}catch (SQLException e) {
			System.out.println("\nSQLException Occured -> "+e.getMessage());
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}