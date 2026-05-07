import java.io.Console;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class SelectQuery{
	public static void main(String args[]){
		Console console = null;
		Connection connect = null;
		PreparedStatement pstmnt = null;
		ResultSet rset = null;
		
		try{
			
			System.out.println("\n-:Enter the Connection-Establishing Details:-");
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			console = System.console();
			String url = console.readLine("\nURL     -> ");
			String uname = console.readLine("\nUSERNAME    -> ");
			char[]password = console.readPassword("\nPASSWORD  -> ");
			String pswd = new String(password);
			
			connect = DriverManager.getConnection(url,uname,pswd);
			
			if(connect != null){
			   String selectQuery =console.readLine("\nEnter the query : \n");
				pstmnt = connect.prepareStatement(selectQuery);
				rset = pstmnt.executeQuery();
			}
			if(rset!= null){
			  System.out.println("\nPID\tPNAME\tJERSY\tBATTING\tBOWLING\t\tAGE");
			  System.out.println("~~~~\t~~~~~~~~~\t\t~~~~\t~~~~~\t~~~~~~~\t\t~~~~~");
			  rset = pstmnt.getResultSet();
			  while(rset.next()){
		        System.out.println(rset.getInt(1)+"\t"+rset.getString(2)+"\t\t"+rset.getInt(3)+"\t"+rset.getString(4)+"\t"+rset.getString(5)+"\t\t"+rset.getInt(6));
			}
			}			
		}catch(SQLException sqe){
			System.out.println("\nSQLException Occured :: "+sqe.getMessage());
		}catch(Exception e){
			System.out.println("\nException Occured :: "+e.getMessage());
		}finally{
			
			try{
				if(rset !=null)rset.close();
				if(pstmnt !=null)pstmnt.close();
				if(connect !=null)connect.close();
			}catch(SQLException sqe){
				System.out.println("\nSQLException Occured :: "+sqe.getMessage());
			}
				
		}
	}
}