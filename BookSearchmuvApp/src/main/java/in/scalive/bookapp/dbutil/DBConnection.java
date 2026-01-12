package in.scalive.bookapp.dbutil;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
      private static Connection conn;
      static {
    	  try {
    		  conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","javabked","vipin123");
    		  System.out.println("Connection done");
    	  }catch(SQLException ex){
    		  System.out.println("Connection not opened:"+ex.getMessage());
    		  
    	  }
      }
      public static Connection getConnection() {
    	  return conn;
      }
      public static void closeConnection() {
    	  if(conn!=null) {
    		  try {
    			  conn.close();
    		  }catch(SQLException ex){
        		  System.out.println("Connection not closed:"+ex.getMessage());
        		  
        	  }
    	  }
      }
}
