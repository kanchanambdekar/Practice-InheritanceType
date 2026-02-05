package Inheritancetype;

public class Train extends RailwaySystem{
	public void trainDetails() {
		System.out.println("Train has train number and route");
	
	}
     public static void main (String[]args) {
    	 RailwaySystem Rs= new RailwaySystem();
    	 Rs.rules();
    	 Passenger p = new Passenger();
    	 p.passengerDetails();
    	 Train t =new Train();
    	 t.trainDetails();
    	 Ticket ti =new Ticket();
    	 ti.TicketInfo();
    	 
    	 
     }
}
