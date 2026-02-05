package Inheritancetype;

public class FamilyInsurance extends HealthInsurance  {
	public void familyplan() {
		System.out.println("Family insusrance covers all family members");
	}

	public static void main(String[] args) {
		FamilyInsurance FI =new FamilyInsurance();
		FI.LICinsurance();
		FI.healthcoverage();
		FI.familyplan();
		

	}

}

