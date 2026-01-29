package random;

import java.util.Scanner;

public class Student {
	private int roll_no;
	private String name;
	
		
	public static void main(String[] args) {
		Student student = new Student();
		
		student.getDetails();
		student.displayDetails();
	}
	
	public void getDetails() {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Roll Number: ");
		this.roll_no = scanner.nextInt();
		scanner.nextLine(); 
		
		System.out.print("Enter Name: ");
		this.name = scanner.nextLine();
		
		scanner.close();
	}
	
	public void displayDetails() {
		System.out.println("Roll Number: " + this.roll_no);
		System.out.println("Name: " + this.name);
	}

}
