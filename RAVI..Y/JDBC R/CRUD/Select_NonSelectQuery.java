import java.io.Console;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Select_NonSelectQuery{
	public static void main(String args[]){
		
		Console console = null;
		Connection connect = null;
		PreparedStatement pstmnt = null;
		ResultSet rset = null;
		
		try{
			
			System.out.println("\n-:Enter the Connection-Establishing Details:-");
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			
			console = System.console();
			String url = console.readLine("\nURL     -> ");
			String uname = console.readLine("\nUSERNAME   -> ");
			char[]password = console.readPassword("\nPASSWORD   -> ");
			String pswd = new String(password);
			
			connect  = DriverManager.getConnection(url,uname,pswd);
			if(connect != null){
				String query = console.readLine("\nEnter the query : \n");
				pstmnt = connect.prepareStatement(query);
				
				if(pstmnt != null){
					
					boolean flag = pstmnt.execute();
					
					if(flag == true){
						//select query
						rset = pstmnt.getResultSet();
						System.out.println("\nSID\tSNAME\t\tSAGE");
						System.out.println("~~~~\t~~~~~~~~\t~~~~");
						
						if(rset != null){
							
							while(rset.next()){
								System.out.println(rset.getInt(1)+"\t"+rset.getString(2)+"\t"+rset.getString(3));
							}
						}
						
					}else{
						//non-select query
						int rowCount = pstmnt.executeUpdate();
						if(rowCount>0){
							System.out.println("\nno.of records affected : "+rowCount);
						}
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
				if(connect !=null)connect.close();
			}catch(SQLException sqe){
				System.out.println("\n"+sqe.getMessage());
			}
		}
	}
}