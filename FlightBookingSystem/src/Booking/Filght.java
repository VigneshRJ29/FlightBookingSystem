package Booking;

public class Filght {
	private String flightNo;
	private String start;
	private String destination;
	private double price;
	
	public Filght(String flightNo,String start,String destination,double price) {
		this.flightNo=flightNo;
		this.start=start;
		this.destination=destination;
		this.price=price;
	}
	
	public String getFligthNo() {
		return flightNo;
	}
	
	public String getStart() {
		return start;
	}
	
	public String getDestination() {
		return destination;
	}
	
	public double getPrice() {
		return price;
	}
}
