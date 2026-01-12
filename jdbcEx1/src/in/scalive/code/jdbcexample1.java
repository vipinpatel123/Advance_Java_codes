package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcexample1 {
	public static void main(String[]args) {
		try {
			Connection conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","javabked","vipin123");
			System.out.println("connection done");
			Statement st=conn.createStatement();
			ResultSet rs=st.executeQuery("Select emp_name,sal from emp");
			while(rs.next()) {
				String ename=rs.getString(1);
				double sal=rs.getDouble(2);
				System.out.println("Name:"+ename+",salary:"+sal);
			}
			conn.close();
			System.out.println("Successfuly closed the connection");
		}catch (SQLException ex) {
			System.out.println("Exception:"+ex.getMessage());
		}
	}

}
