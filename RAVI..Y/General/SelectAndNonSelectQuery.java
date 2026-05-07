import java.io.Console;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class SelectAndNonSelectQuery{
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
			   String insertQuery = "INSERT INTO MI(PID,PNAME,JERSY,BATTING,BOWLING,AGE) VALUES (?,?,?,?,?,?)";
				pstmnt = connect.prepareStatement(query);
				
				if(pstmnt!=null){
						while(true){
							int pid =  Integer.parseInt(console.readLine("\nPID     -> "));
							String pname = console.readLine("\nPNAME   -> ");
							int jersy = Integer.parseInt(console.readLine("\nJERSY     -> "));
							String bat=console.readLine("\nBATTING     -> ");
							String bowl=console.readLine("\nBOWLING     -> ");
							int age=Integer.parseInt(console.readLine("\nAGE     -> "));
							
							pstmnt.setInt(1,pid);
							pstmnt.setString(2,pname);
							pstmnt.setInt(3,jersy);
							pstmnt.setString(4,bat);
							pstmnt.setString(5,bowl);
							pstmnt.setInt(6,age);
							
							pstmnt.addBatch();
							
							String option = console.readLine("\nDo you want to insert one more record [YES/NO] :");
							
							if(option.equalsIgnoreCase("no")){
								break;
							}
							
						}
						int []rowCount=pstmnt.executeBatch();
						
						System.out.println("\nNO.OF RECORDS INSERTED  : "+rowCount.length);
					}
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