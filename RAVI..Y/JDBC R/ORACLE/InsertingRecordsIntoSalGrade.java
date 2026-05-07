import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class InsertingRecordsIntoSalGrade{
private static final String url = "jdbc:oracle:thin:1521:@localhost:xe";
private static final String uname = "Ravi";
private static final String pswd = "";
private static  String[] insert_queris= {
                                  "INSERT INTO SALGRADE VALUES (1,700,1200)",
                                  "INSERT INTO SALGRADE VALUES (2,1201,1400)",
                                  "INSERT INTO SALGRADE VALUES (3,1401,2000)",
                                  "INSERT INTO SALGRADE VALUES (4,2001,3000)",
                                  "INSERT INTO SALGRADE VALUES (5,3001,9999)"};

public static void main(String[] args) {
    
    try(Connection connect = DriverManager.getConnection(url,uname,pswd)){

        for (String query : insert_queris) {
            
            try(PreparedStatement pst = connect.prepareStatement(query)){

                 pst.executeUpdate();
            }
        }

        //int records[] = pst.executeBatch();
        //System.out.println("\nno.of records inserted :"+records.length);
    }catch (SQLException e) {
        e.printStackTrace();
    }catch (Exception e) {
        e.printStackTrace();
    }
}
}