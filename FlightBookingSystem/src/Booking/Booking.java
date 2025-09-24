package Booking;

public class Booking {
	private Passanger passanger;
	private Filght flight;
	private String date;
	
	
	public Booking(Passanger passanger,Filght flight,String date) {
		this.passanger=passanger;
		this.flight=flight;
		this.date=date;
	}
	
	public void display() {
		System.out.println("Passanger : "+passanger.getName()+" - "+passanger.getContact());
		System.out.println("Flight : "+flight.getFligthNo()+"  "+flight.getStart()+"-"+flight.getDestination());
		System.out.println("Date : "+date+"  Rs."+flight.getPrice());
		System.out.println("--------------------------");
	}
}
