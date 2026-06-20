package Model;

public class Admin extends User {
	private double min_balence;
	public Item getC() {
		return c;
	}
	public double getMin_balence() {
		return min_balence;
	}
	public Admin(int id, String name,Item c,double min) {
		super(id,name,c);
		min_balence=min;
	}
	@Override
	public String details() {
	return "Admin name:"+super.name+"\n"+"id:"+super.id;
	}

}
