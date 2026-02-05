package Inheritancetype;

public class Book extends Section{
	public void bookName() {
		System.out.println("core java");
	}

	public static void main(String[] args) {
		Book B = new Book();
		B.libraryName();
		B.DepartmentName();
		B.bookName();
		

	}

}
