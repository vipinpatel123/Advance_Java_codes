package in.scalive.code;

import java.sql.Connection;


import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;



public class jdbcexample5 {
	public static void main(String[]args) {
		Connection conn=null;
		try {
			 conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","javabked","vipin123");
			System.out.println("connection done");
			Statement st=conn.createStatement();
			Scanner kb=new Scanner(System.in);
			System.out.println("Enter dept:");
			int dept=kb.nextInt();
			
			System.out.println("Enter increment amount for salary:");
			double increment=kb.nextDouble();
			
			
			
		String sql="Update emp set sal=sal+"+increment+"where dept="+dept;
			int count=st.executeUpdate(sql);
			if(count==0) {
				System.out.println("No records updated!");
				
			}else {
				System.out.println(count+"records updated!");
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
				System.out.println("Exception in closing the connection"+ex.getMessage());
			}
		}
	}

}
