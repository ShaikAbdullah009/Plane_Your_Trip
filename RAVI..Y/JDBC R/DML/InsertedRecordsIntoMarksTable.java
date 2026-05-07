import java.util.Scanner;
import java.util.InputMismatchException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertedRecordsIntoMarksTable {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USERNAME = "HR";
    private static final String PASSWORD = "HR";
    private static final String INSERT_QUERY = "INSERT INTO MARKS(STUDENT_CODE, STUDENT_YEAR, SUBJECT1, SUBJECT2, SUBJECT3, TOTAL_MARKS, DEPARTMENT) VALUES(?,?,?,?,?,?,?)";

    public static void main(String[] args) {
        try (Connection connect = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement pst = connect.prepareStatement(INSERT_QUERY);
             Scanner sc = new Scanner(System.in)) {

            while (true) {
                try {
                    // Collecting input from the user
                    System.out.print("\nStudent Code: ");
                    int scode = sc.nextInt();

                    System.out.print("\nYear: ");
                    int year = sc.nextInt();

                    System.out.print("\nSubject 1 Marks: ");
                    int sub1 = sc.nextInt();

                    System.out.print("\nSubject 2 Marks: ");
                    int sub2 = sc.nextInt();

                    System.out.print("\nSubject 3 Marks: ");
                    int sub3 = sc.nextInt();

                    System.out.print("\nDepartment: ");
                    String dept = sc.next();

                    // Setting values to PreparedStatement
                    pst.setInt(1, scode);
                    pst.setInt(2, year);
                    pst.setInt(3, sub1);
                    pst.setInt(4, sub2);
                    pst.setInt(5, sub3);
                    pst.setInt(6, sub1 + sub2 + sub3);
                    pst.setString(7, dept);

                    // Adding the batch
                    pst.addBatch();

                    // Asking the user if they want to insert another record
                    System.out.print("\nDo you want to insert one more record [Yes / No]? ");
                    String option = sc.next();

                    if (option.equalsIgnoreCase("no")) {
                        break;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("\nInputMismatchException Occurred: " + e.getMessage());
                    sc.next(); // Clear the invalid input
                } catch (Exception e) {
                    System.out.println("\nException Occurred: " + e.getMessage());
                    break;
                }
            }

            // Executing the batch of insert statements
            int[] insertedRecords = pst.executeBatch();
            System.out.println("\nNumber of records inserted: " + insertedRecords.length);

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
