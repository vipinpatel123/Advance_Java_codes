package in.scalive.code;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;



public class jdbcexample6 {
	public static void main(String[]args) {
		Connection conn=null;
		try {
			 conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","javabked","vipin123");
			System.out.println("connection done");
			Statement st=conn.createStatement();
			Scanner kb=new Scanner(System.in);
			System.out.println("Enter empno:");
			int empno=kb.nextInt();
			
			System.out.println("Enter empname:");
			String empname=kb.next ();
			
			System.out.println("Enter salary:");
			double sal=kb.nextDouble();
			
			System.out.println("Enter comm:");
			int comm=kb.nextInt();
			
			System.out.println("Enter dept:");
			int dept=kb.nextInt();
			
		String sql="insert into emp values("+empno+",'"+empname+"',"+sal+","+comm+","+dept+")";
			int count=st.executeUpdate(sql);
			System.out.println("Rec inserted:"+count);
						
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
