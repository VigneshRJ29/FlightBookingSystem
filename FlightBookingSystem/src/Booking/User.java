package Booking;

abstract public class User {
	protected String name;
	
	public User(String name) {
		this.name=name;
	}
	
	abstract void getMenu();
}
