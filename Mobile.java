package Inheritancetype;

public class Mobile extends ElectronicProduct {
	public void internet() {
		System.out.println("Mobile supports internet and apps");
	}

	public static void main(String[] args) {
		Mobile M = new Mobile();
		M.powerOn();
		M.internet();

	}

}
