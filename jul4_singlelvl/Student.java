package jul4_singlelvl;

import java.util.Scanner;

public class Student
{
	int rollno;
	String name;
	Scanner sc=new Scanner(System.in);
	
	void inputStudent()
	{
		System.out.println("Enter Rollno: ");
		rollno=sc.nextInt();
		System.out.println("Enter name: ");
		name=sc.next();
	}
}
