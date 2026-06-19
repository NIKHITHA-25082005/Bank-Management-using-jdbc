package com.mits.Main;
import java.util.*;
import com.mits.dao.*;
import com.mits.service.*;
public class Bank_Management {

	public static void main(String[] args) {
		CustomerService cus=new CustomerService();
		Scanner m=new Scanner(System.in);
		int choice;
		do {
			System.out.println("======================================\n1)Insert\n2)update\n3)Delete\n4)Read\n5)DisplayBalence\n6)Exit\n======================================");
			System.out.println("Enter your choice:");
			choice=m.nextInt();
			switch(choice)
			{
			case 1->{
			    System.out.println("Enter id:");
			    int id = m.nextInt();

			    System.out.println("Enter name:");
			    String name = m.next();

			    System.out.println("Enter balance:");
			    double bal = m.nextDouble();

			    System.out.println("Enter email:");
			    String email = m.next();

			    System.out.println("Enter password:");
			    String pswd = m.next();

			    System.out.println("Enter account number:");
			    String acc_num = m.next();

			    cus.createCustomer(id, name, bal, email, pswd, acc_num);
			}
			case 2->{
			System.out.println("Enter id for updation");
			int id=m.nextInt();
			m.nextLine();
			System.out.println("Enter columns which are needed for updation(comma separated):");
			String s=m.nextLine();
			String str[]=s.split(",");
			System.out.println("You entered: " + s);
			for(String op:str)
			{
				if(op.equals("name"))
				{
			System.out.println("Enter updated name:");
			String q=m.nextLine();
			cus.update_Name_Customer(id,q);
				}
				else if(op.equals("balence"))
				{
					System.out.println("Enter balence:");
					double bal=m.nextInt();
					cus.update_balence_Customer(id,bal);
				}
				else if(op.equals("email"))
				{
					System.out.println("Enter email");
					String email=m.next();
					cus.update_email_Customer(id,email);
				}
				else if(op.equals("password"))
				{
					System.out.println("Enter password");
					String pswd=m.nextLine();
					cus.update_pswd_Customer(id,pswd);
				}
				else if(op.equals("acc_no"))
				{
					System.out.println("Enter account_num");
					String acc_num=m.nextLine();
					cus.update_acc_Customer(id,acc_num);
				}
			}
			}
			case 3->{
				System.out.println("Enter id for deletion");
				int id=m.nextInt();
				cus.delete(id);
			}
			case 4->{
				System.out.println("Enter id for Reading values");
				int id=m.nextInt();
				cus.read(id);
			}
			case 5->{
				System.out.println("Enter id");
				int id=m.nextInt();
				System.out.println("Enter password");
				String pswd=m.next();
				cus.display(id,pswd);
			}
			case 6->{
				return;
			}
			}
		}while(true);
	}

}
