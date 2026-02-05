package Inheritancetype;

public class Auto extends Transport{
	public void autoInfo() {
		System.out.println("Auto is used for short distance travel");
	}

	public static void main(String[] args) {
		Transport T =new Transport();
		T.publictransport();
		Bus B=new Bus();
		B.busInfo();
		Metro M =new Metro();
		M.metroInfo();
        Auto A =new Auto();
        A.autoInfo();
	}

}
