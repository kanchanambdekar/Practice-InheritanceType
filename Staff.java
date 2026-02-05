package Inheritancetype;

public class Staff extends University{
	public void manage() {
		System.out.println("Staff manages university adminstration");
	}
public static void main(String[]args) {
	University U=new University();
	U.sppu();
	Student S = new Student();
    S.studentInfo();
	Professor P =new Professor();
	P.teach();
	Staff s = new Staff();
	s.manage();
}
}
