import java.io.Console;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
class FetchingStudentsDetails{
	public static void main(String args[]){
		
		Console console = null;
		Connection connect = null;
		PreparedStatement pstmnt = null;
		ResultSet resultSet = null;
		
		try{
			console = System.console();
			
			System.out.println("\n-:Enter the Connection-Establishing Details:-");
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			
			String url = console.readLine("\nURL     -> ");
			String uname = console.readLine("\nUSER NAME    -> ");
			char[]password = console.readPassword("\nPASSWORD   -> ");
			String pswd = new String(password);
			
			connect = DriverManager.getConnection(url,uname,pswd);
			
			if(connect != null){
				
				String selectQuery = console.readLine("\nEnter the query : \n");
				pstmnt = connect.prepareStatement(selectQuery);
				
				if(pstmnt != null){
					resultSet = pstmnt.executeQuery();
					if(resultSet != null){
						System.out.println("\nSID\tSNAME\tDEPT\tPHNO");
						System.out.println("~~~\t~~~~~\t~~~~\t~~~~~~~~");
						while(resultSet.next() == true){
							System.out.println(resultSet.getInt(1)+"\t"+resultSet.getString(2)+"\t"+resultSet.getString(3)+"\t"+resultSet.getBigDecimal(4));
						}
					}
				}
				 
			}
		}catch(SQLException sqe){
			System.out.println("\n"+sqe.getMessage());
		}catch(Exception e){
			e.printStackTrace();
		}finally{
			try{
				
				if(resultSet != null)resultSet.close();
				if(pstmnt != null)pstmnt.close();
				if(connect != null)connect.close();
			}catch(SQLException sqe){
				
				System.out.println("\n"+sqe.getMessage());
			}
		}
	}
}