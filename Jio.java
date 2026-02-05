package Inheritancetype;

public class Jio extends TelecomService {
	public void InternetService() {
		System.out.println("Jio provides high speed 4G/5G internet");
	}
  public static void main(String[]args) {
	  Jio Jio = new Jio();
	      Jio.provideNetwork();
	      Jio.InternetService();
	      
	  
			  
  }
}
