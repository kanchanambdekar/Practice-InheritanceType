package Inheritancetype;

public class LuxuryHotel extends Hotel {
	public void luxuxryFacilities() {
		System.out.println("Luxury hotel provides swimming pool and spa");
	}

	public static void main(String[] args) {
	 LuxuryHotel LH =new LuxuryHotel();{
		 LH.facilities();
		 LH.luxuxryFacilities();
	 }
	 

	}

}
