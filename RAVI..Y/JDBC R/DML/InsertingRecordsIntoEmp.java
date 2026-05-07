import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertingRecordsIntoEmp {
    private static String url = "jdbc:oracle:thin:@localhost:1521:xe";
    private static String uname = "HR";
    private static String pswd = "HR";

    private static String[] insert_queries = {
        "INSERT INTO SALGRADE VALUES (1,700,1200)",
        "INSERT INTO SALGRADE VALUES (2,1201,1400)",
        "INSERT INTO SALGRADE VALUES (3,1401,2000)",
        "INSERT INTO SALGRADE VALUES (4,2001,3000)",
        "INSERT INTO SALGRADE VALUES (5,3001,9999)"
    };

    public static void main(String[] args) {
        try (Connection connect = DriverManager.getConnection(url, uname, pswd)) {
            int count = 0;
            for (String query : insert_queries) {
                try (PreparedStatement pst = connect.prepareStatement(query)) {
                    count += pst.executeUpdate();
                }
            }
            System.out.println("no.of records inserted: " + count);
        } catch (SQLException e) {
            System.out.println("\n" + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
