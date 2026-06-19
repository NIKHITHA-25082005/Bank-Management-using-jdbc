package com.mits.service;
import java.sql.*;
import com.mits.dao.*;
public class CustomerService {
	static Connection con=null;
		public void createCustomer(int id, String name,double bal,
                String email, String pswd, String acc_num) {

try {
con = ConnectionManager.getConnectionex();

PreparedStatement ps =
 con.prepareStatement("insert into customer values(?,?,?,?,?,?)");

ps.setInt(1, id);
ps.setString(2, name);
ps.setDouble(3, bal);
ps.setString(4, email);
ps.setString(5, pswd);
ps.setString(6, acc_num);

int res = ps.executeUpdate();

if(res > 0) {
 System.out.println("Customer created successfully");
 con.commit();
}
else {
 System.out.println("Insertion failed");
 con.rollback();
}
con.close();
}
catch(Exception e) {
e.printStackTrace();
}
}
		public void update_balence_Customer(int id, double bal) {
		    try {
		        con = ConnectionManager.getConnectionex();

		        PreparedStatement ps =
		                con.prepareStatement("update customer set balence=? where id=?");

		        ps.setDouble(1, bal);
		        ps.setInt(2, id);

		        int res = ps.executeUpdate();

		        if (res > 0) {
		            System.out.println("Balance updated successfully");
		            con.commit();
		        }
		        else {
		            System.out.println("Customer not found");
		        con.rollback();
		        }
		        con.close();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
	
		public void update_Name_Customer(int id, String name) {
		    try {
		        con = ConnectionManager.getConnectionex();

		        PreparedStatement ps =
		                con.prepareStatement("update customer set name=? where id=?");

		        ps.setString(1, name);
		        ps.setInt(2, id);

		        int res = ps.executeUpdate();

		        if (res > 0) {
		            System.out.println("Name updated successfully");
		            con.commit();
		        }
		        else {
		            System.out.println("Customer not found");
		            con.rollback();
		        }
		        con.close();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
		public void update_email_Customer(int id, String email) {
		    try {
		        con = ConnectionManager.getConnectionex();

		        PreparedStatement ps =
		                con.prepareStatement("update customer set email=? where id=?");

		        ps.setString(1, email);
		        ps.setInt(2, id);

		        int res = ps.executeUpdate();

		        if (res > 0) {
		            System.out.println("Email updated successfully");
		            con.commit();
		        }
		        else {
		            System.out.println("Customer not found");
		            con.rollback();
		        }
		        con.close();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
		public void update_pswd_Customer(int id, String pswd) {
		    try {
		        con = ConnectionManager.getConnectionex();

		        PreparedStatement ps =
		                con.prepareStatement("update customer set password=? where id=?");

		        ps.setString(1, pswd);
		        ps.setInt(2, id);

		        int res = ps.executeUpdate();

		        if (res > 0) {
		            System.out.println("Password updated successfully");
		            con.commit();
		        }
		        else {
		            System.out.println("Customer not found");
		            con.rollback();
		        }
		        con.close();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
		public void update_acc_Customer(int id, String acc_num) {
		    try {
		        con = ConnectionManager.getConnectionex();

		        PreparedStatement ps =
		                con.prepareStatement("update customer set acc_num=? where id=?");

		        ps.setString(1, acc_num);
		        ps.setInt(2, id);

		        int res = ps.executeUpdate();

		        if (res > 0) {
		            System.out.println("Account Number updated successfully");
		            con.commit();
		        }
		        else {
		            System.out.println("Customer not found");
		            con.rollback();
		        }
		        con.close();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
	public void delete(int id) {
		try {
			con = ConnectionManager.getConnectionex();
			  PreparedStatement ps =
		                con.prepareStatement("delete from customer where id=?");

		        ps.setInt(1, id);
		        int res=ps.executeUpdate();
		if(res>0)
		{
			con.commit();
			System.out.println(res+" rows deleted");
		}
		else {
			con.rollback();
			System.out.println("No id found");
		}
		con.close();
		}
		catch(Exception e)
		{
			
		}
	}
	public void read(int id)
	{
		try {
			con = ConnectionManager.getConnectionex();
			PreparedStatement ps =
	                con.prepareStatement("select* from customer where id=?");
	        ps.setInt(1, id);
	       ResultSet r=ps.executeQuery();
		boolean flag=true;
		while(r.next())
		{
			flag=false;
System.out.println(r.getInt(1)+"  "+r.getString(2)+"  "+r.getDouble(3)+"  "+r.getString(4)+"  "+r.getString(5)+"  "+r.getString(6)+"  ");
		}
		if(flag)
		{
System.out.println("Users not found");
		}
		con.commit();
		con.close();
		}
		catch(Exception e)
		{
			
		}
		
	}
	public void display(int id, String pswd) {
		try {
			con = ConnectionManager.getConnectionex();
			PreparedStatement ps =
	                con.prepareStatement("select balence from customer where id=? and password=?");
	        ps.setInt(1, id);
	        ps.setString(2, pswd);
	        ResultSet r=ps.executeQuery();
		boolean flag=true;
		while(r.next())
		{
			flag=false;
System.out.println(r.getString(1));
		}
		if(flag)
		{
System.out.println("Users not found");
		}
		con.commit();
		con.close();
		}
		catch(Exception e)
		{
			
		}
	}
	
	}
