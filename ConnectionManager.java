package com.mits.dao;
import java.sql.*;
public class ConnectionManager {
	static Connection con=null;
public static Connection getConnectionex()throws ClassNotFoundException,SQLException
{
	Class.forName("com.mysql.cj.jdbc.Driver");
	con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_bank","root", "r00t1234");
	con.setAutoCommit(false);
	return con;
}
public static void rollback() throws SQLException
{
	con.rollback();
	con.close();
}
public static void commit() throws SQLException{
	con.commit();
	con.close();
}
}
