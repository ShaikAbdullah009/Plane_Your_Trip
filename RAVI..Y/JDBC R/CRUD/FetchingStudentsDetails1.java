import java.io.Console;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class FetchingStudentsDetails1{
	public static void main(String[] args) {
		
		Connection connect = null;
		PreparedStatement pstmnt = null;
		ResultSet rset= null;
		Console console = null;
		try{

			console = System.console();
			String url = console.readLine("\nUrl : ");
			String uname =  console.readLine("\nUsername : ");
			char[]password =console.readPassword("\nPassword : ");
			String pswd = new String(password);

			connect = DriverManager.getConnection(url,uname,pswd);

			if(connect != null){
				String selectQuery = console.readLine("\nEnter the selectQuery : \n");
				pstmnt = connect.prepareStatement(selectQuery);

				if(pstmnt != null){
					rset = pstmnt.executeQuery();

					if(rset != null){
						System.out.println("\nSid\tSname\tSage");
						System.out.println("~~~\t~~~~~~~~\t~~~~");
						while(rset.next())
							System.out.println(rset.getInt(1)+"\t"+rset.getString(2)+"\t"+rset.getInt(3));
					}
				}
			}

		}catch(SQLException sqe){
			System.out.println("\n"+sqe.getMessage());
		}catch(Exception e){
			System.out.println("\n"+e.getMessage());
		}finally{

			try{
				if(rset != null)rset.close();
				if(pstmnt != null)pstmnt.close();
				if(connect != null)connect.close();
			}catch(SQLException sqe){
				System.out.println("\n"+sqe.getMessage());
			}
		}
	}
}