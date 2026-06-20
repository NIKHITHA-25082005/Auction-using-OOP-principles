package View;
import java.util.*;
import Controller.*;
import Model.Admin;
import Model.Item;
public class Main {
public static void main(String[]args)
{
	
	Scanner m=new Scanner(System.in);
	MainManagement cntr=new MainManagement();
	Item c=null;
	Admin d=null;
	while(true)
	{
System.out.println("=======================\n1)create item\n"+"2)create admin\n"+"3)create bidder\n"+"4)view results\n"+"5)exit\n==================");
		int op=m.nextInt();
		if(op==1)
		{
	System.out.println("Enter id of item:");
	int id=m.nextInt();
	System.out.println("Enter name of item:");
	String name=m.next();
	c=cntr.createItem(id,name);
//	System.out.println(c.getItem_id()+","+c.getItem_name());
		}
		else if(op==2)
		{
			if(c==null)
			{
		System.out.println("Dear admin pls choose the item first:");
			}
		else {
	System.out.println("Enter ur id Admin:");
	int id=m.nextInt();
	System.out.println("Enter password:");
	String name=m.next();
	if(id==1234 && name.equals("Admin")) {
		System.out.println("Login successful");
	System.out.println("This was your product :"+c.getItem_name());
	System.out.println("enter minimum value for the product:");
	double min=m.nextDouble();
	d=cntr.createAdmin(id, name, c, min);
	}
	else {
		System.out.println("Login unsucessful please try again");
	}
		}
		}
		else if(op==3)
		{
			if(c==null || d==null)
			{
				System.out.println("Admin and item has not been set yet");	
			}
			else {
			System.out.println("Enter id:");
			int id=m.nextInt();
			System.out.println("Enter name:");
			String name=m.next();
			System.out.println("Enter the amount u want to bid for "+c.getItem_name()+":");
			double min=m.nextDouble();
			cntr.createBidder(id, name, c, id);	
			}
		}
		else if(op==4)
		{
			cntr.ViewResults();
		}
		else if(op==5){
			System.out.println("Exiting with code 0");
			return;
		}
		else {
			System.out.println("Invalid");
		}
	}
}
}
