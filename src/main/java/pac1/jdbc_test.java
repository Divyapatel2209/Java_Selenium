package pac1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbc_test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url = "jdbc:mysql://127.0.0.1:3306/java11";
		String user = "root";
		String password = "Java";
		
		try (Connection con=DriverManager.getConnection(url,user,password))
				{
					System.out.println("Connect to DB");
					String insertsql = "INSERT INTO students(id,name,age)VALUES(? , ?,?)";
					
					try(PreparedStatement pstmt = con.prepareStatement(insertsql))
					{
						pstmt.setInt(1, 101);
						pstmt.setString(2, "Divya");
						pstmt.setInt(3 , 21);
						int rows = pstmt.executeUpdate();
						System.out.println("Inserted:"+rows);
					}
			
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
       String readsql = "SELECT * FROM students";
		
		
		try(Statement stmt=con.createStatement())
		{
			ResultSet rs = stmt.executeQuery(readsql);
			
			while(rs.next())
			{
				System.out.println("id:"+rs.getInt("id"));
				System.out.println("name:"+rs.getString("name"));
				System.out.println("id:"+rs.getInt("age"));
			}
		}
		
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
		String updatesql = "UPDATE students SET age=? WHERE id=?";
		
		try(PreparedStatement pstmt1=con.prepareStatement(updatesql))
				{
					pstmt1.setInt(1 , 102);
					pstmt1.setInt(2,103);
					
					int rows = pstmt1.executeUpdate();
					System.out.println("Updated:"+rows);
					
					
				}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
				}
		
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}
}

