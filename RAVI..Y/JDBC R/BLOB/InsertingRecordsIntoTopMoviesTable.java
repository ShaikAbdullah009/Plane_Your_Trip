import java.util.Scanner;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.InputMismatchException;

public class InsertingRecordsIntoTopMoviesTable {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String UNAME = "Ravi";
    private static final String PSWD = "Venkat";
    private static final String INSERT_QUERY = "INSERT INTO TOP_MOVIES (MID, MOVIE_NAME, RELEASE_YEAR, VERDICT, IMAGE) VALUES (?, ?, ?, ?, ?)";

    public static void main(String[] args) {

        File images[] = new File[5];
        insertImages(images);
        FileInputStream fis[] = new FileInputStream[5];

        try {
            for (int i = 0; i < images.length; ++i) {
                fis[i] = new FileInputStream(images[i]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (Connection connect = DriverManager.getConnection(URL, UNAME, PSWD);
             PreparedStatement pst = connect.prepareStatement(INSERT_QUERY);
             Scanner sc = new Scanner(System.in)) {

            for (int i = 0; i < images.length; ++i) {
                try {
                    System.out.print("\nMovie ID :: ");
                    int id = sc.nextInt();
                    sc.nextLine();  // Consume newline

                    System.out.print("\nMovie Name :: ");
                    String mname = sc.nextLine();

                    System.out.print("\nRelease Year [DD-MON-YYYY] :: ");
                    String strDate = sc.next();
                    Date ryear = convertToDate(strDate);

                    System.out.print("\nVerdict :: ");
                    String verdict = sc.next();

                    pst.setInt(1, id);
                    pst.setString(2, mname);
                    pst.setDate(3, ryear);
                    pst.setString(4, verdict);
                    pst.setBinaryStream(5, fis[i]);

                    pst.addBatch();

                    System.out.print("\nDo you want to insert one more record [yes / no] :: ");
                    String response = sc.next();

                    if (response.equalsIgnoreCase("no")) break;

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please try again.");
                    sc.next(); // Clear the invalid input
                } catch (SQLException | ParseException e) {
                    e.printStackTrace();
                    break;
                }
            }

            int[] records = pst.executeBatch();
            System.out.println("\nNumber of records inserted: " + records.length);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                for (FileInputStream fi : fis) {
                    if (fi != null) fi.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void insertImages(File images[]) {
        images[0] = new File("Harry Potter.jpeg");
        images[1] = new File("Bharateeyudu.jpeg");
        images[2] = new File("Dasavatharam.jpg");
        images[3] = new File("Sivaji.jpeg");
        images[4] = new File("Yuganiki Okkadu.jpeg");
    }

    private static Date convertToDate(String dateStr) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
        java.util.Date date = sdf.parse(dateStr);
        return new Date(date.getTime());
    }
}
