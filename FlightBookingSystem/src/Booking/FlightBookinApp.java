package Booking;
import java.util.*;


public class FlightBookinApp {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Admin admin =new Admin("Thiru");
		ArrayList<Passanger> passangers =new ArrayList<>();
		ArrayList<Filght> flights = new ArrayList<>();
		ArrayList<Booking> bookings = new ArrayList<>();
		
		flights.add(new Filght("AI101","Chennai","Ladakh",7000));
		flights.add(new Filght("EK505","Mumbai","Dubai",20000));
		flights.add(new Filght("ING065","Kochin","China",30000));
		
		int passengerIdCounter=1;
		while (true) {
			admin.getMenu();
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:{
				System.out.println("Enter Passenger Name");
				String psName=sc.nextLine();
				System.out.println("Enter Passenger Contact");
				long contact=sc.nextLong();
				
				passangers.add(new Passanger(passengerIdCounter++,psName,contact));
				System.out.println("Passenger registered");
				
				break;}
			case 2:{
				System.out.println("Available flights");
				for(Filght f : flights) {
					System.out.println(f.getFligthNo()+"  "
							+f.getStart()+" : "+f.getDestination()+" Rs."+f.getPrice());
				}
				break;}
			case 3:{
				if(passangers.isEmpty()) {
					System.out.println("Register Passenger");
					break;
				}
				for(Passanger p :passangers) {
					System.out.println(p.getId()+ "  "+p.getName());
				}
				System.out.println("Enter Passenger ID");
				int psId=sc.nextInt();
				sc.nextLine();
				Passanger selectedPassenger=null;
				for(Passanger p: passangers) {
					if(p.getId()==psId) {
						selectedPassenger=p;
					}
				}
				
				if(selectedPassenger==null) {
					System.out.println("Invalid ID");
					break;
				}
				
				System.out.println("Flights");
				for(int i=0;i<flights.size();i++) {
					System.out.println((i+1)+". "+flights.get(i).getFligthNo());
				}
				
				System.out.println("Choose Fligt number");
				int fId=sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter travel date(dd-mm-yyyy)");
				String date = sc.nextLine();
				
				bookings.add(new Booking(selectedPassenger,flights.get(fId+1),date));
				
				System.out.println("Flight Ticket Confirmed");
				
				break;}
			case 4:{
				if(bookings.isEmpty()) {
					System.out.println("No Booking Status...");
					break;
				}
				for(Booking b: bookings) {
					b.display();
				}
				
				break;}
			case 5:{
				//Search flight
				System.out.println("Enter Strat");
				String st=sc.nextLine().toLowerCase();
				System.out.println("Enter Destination");
				String dst =sc.nextLine().toLowerCase();
				
				boolean found =false;
				
				System.out.println("Search results");	
				for(Filght f: flights) {
					if(f.getStart().toLowerCase().equals(st) && f.getDestination().toLowerCase().equals(dst)) {
						System.out.println(f.getFligthNo()+" - "+f.getStart()+"=>"+f.getDestination()+" - "+f.getPrice());
						found=true;
					}
				}
				if(!found) {
					System.out.println("No flights found for this route");
				}
				
				break;}
			case 6:{
				System.out.println("Exit...");
				sc.close();
				System.exit(0);
				break;}
			default:
				System.out.println("Invalid Choice");
			}
		}
		
		
	}
}
