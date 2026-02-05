package Inheritancetype;

public class UPIpayments extends Payment{
	public void upiTransfer() {
		System.out.println("UPIpayment completed succefully");
	}

	public static void main(String[] args) {
		UPIpayments UP= new UPIpayments();
		UP.makepayment();
		UP.upiTransfer();

	}

}
