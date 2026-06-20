package Controller;
import java.util.*;
import Model.*;

public class MainManagement {
	Admin a=null;
	Bidder b=null;
	Item c=null;
	HashMap<Integer,Bidder> h=new HashMap<>();
	public Admin createAdmin(int id,String name,Item c,double bal)
	{
		a=new Admin(id,name,c,bal);
		return a;
	}
	public void createBidder(int id,String name,Item c,double bid)
	{
		b=new Bidder(id, name, c, bid);
		h.put(id, b);
	}
	public Item createItem(int id,String name)
	{
		c=new Item(id,name);
		return c;
	}
	public void ViewResults()
	{
		double max=Double.NEGATIVE_INFINITY;
		int index=-1;
		for(int i:h.keySet())
		{
			System.out.println(i);
			if(h.get(i).getMy_bid()>max)
			{
				max=h.get(i).getMy_bid();
				index=i;
			}
		}
		if(h.containsKey(index))
System.out.println("Congratualations you are the winner:"+h.get(index).details());
		System.out.println(h);
	}
	public void exit()
	{
		System.out.println("Making admin and item null");
		a=null;
		b=null;
		c=null;
		h.clear();
	}
}
