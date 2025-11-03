package jul4_multilvlinhritance;

import java.util.Scanner;

public class Student
{
	int rollno;
	String name;
	Scanner sc=new Scanner(System.in);
	
	void InputStudent()
	{
		System.out.println("Rollno: ");
		rollno=sc.nextInt();
		System.out.println("Name: ");
		name=sc.next();
	}
}
