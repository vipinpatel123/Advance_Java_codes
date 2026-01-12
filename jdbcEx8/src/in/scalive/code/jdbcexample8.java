package in.scalive.code;

import java.sql.Connection;


import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;



public class jdbcexample8 {
	public static void main(String[]args) {
		Connection conn=null;
		try {
			 conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","javabked","vipin123");
			System.out.println("connection done");
			PreparedStatement ps=conn.prepareStatement("Update EMP set sal=sal + ? where dept=?");
		
			Scanner kb=new Scanner(System.in);
			System.out.println("Enter dept:");
			int dept=kb.nextInt();
			
			System.out.println("Enter increment amount:");
			double incr= kb.nextDouble();
			
			ps.setDouble(1,incr);
			ps.setInt(2, dept);
			
		
			int count=ps.executeUpdate();
			if(count==0) {
				System.out.println("no emp found in dept "+dept);
			}else {
				System.out.println(count+"employees got the increment");
			}
			
						
		}catch (SQLException ex) {
			System.out.println("Exception:"+ex.getMessage());
		}finally {
			try {
				if(conn!=null) {
					 conn.close();
					System.out.println("Sucessfuly closed the connection");
				}
			}catch(SQLException ex) {
				System.out.println("Exception in closing the onnection"+ex.getMessage());
			}
		}
	}

}
