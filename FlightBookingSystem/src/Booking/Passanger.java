package Booking;

public class Passanger {
	private int id;
	private String name;
	private long contact;
	
	public Passanger(int id,String name,long contact) {
		this.id=id;
		this.name=name;
		this.contact=contact;
	}
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public long getContact() {
		return contact;
	}
}
