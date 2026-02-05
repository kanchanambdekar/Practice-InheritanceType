package Inheritancetype;

public class Manger extends Company {
	public void mangerwork(){
		System.out.println("Manger manages company employeess");
		
	}

	public static void main(String[] args) {
      Manger M= new Manger();
      M.companyName();
      M.mangerwork();

	}

}
