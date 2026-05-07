import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class StudentDetails{
    private static String url = "jdbc:oracle:thin:@localhost:1521:xe" , uname = "HR" , pswd = "HR";
    private static String SELECT_QUERY = "SELECT COUNTRY_ID,COUNTRY_NAME,REGION_ID FROM COUNTRIES";

    public static void main(String[] args) {
        
        try(Connection connect = DriverManager.getConnection(url,uname,pswd);
           PreparedStatement pst = connect.prepareStatement(SELECT_QUERY);
           ResultSet rset = pst.executeQuery()){

            System.out.println("\nCountry_ID\tCountry_Name\tRegion_ID");
            System.out.println("~~~~~~~\t~~~~~~~~~~~~~~~~\t~~~~~~~~~~~");

            while (rset.next()) {
                
                System.out.println(rset.getString(1)+"\t"+rset.getString(2)+"\t"+rset.getInt(3));
            }
        }catch (SQLException e) { 
            e.printStackTrace();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}