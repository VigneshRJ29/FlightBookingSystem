package Booking;

public class Admin extends User {
	public Admin(String name) {
		super(name);
	}
	
	@Override
	public void getMenu() {
		System.out.println("Welcome "+name);
		System.out.println("1.Register Passenger");
		System.out.println("2.Flight details");
		System.out.println("3.Flight Booking");
		System.out.println("4.View Booking");
		System.out.println("5.Search Flights");
		System.out.println("6.Exit");
		
	}
}
