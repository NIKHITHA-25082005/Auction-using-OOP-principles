package Model;

public class Bidder extends User {
	private double my_bid;
	public Bidder(int id, String name, Item c,double bid) {
		super(id, name, c);
		my_bid=bid;
	}

	public double getMy_bid() {
		return my_bid;
	}

	@Override
	public String details() {
		return "\nname=" + name +"\n"+ "\nBidder id=" + id +"\n";
	}
	}
