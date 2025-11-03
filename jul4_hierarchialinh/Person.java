package jul4_hierarchialinh;

import java.util.Scanner;

public class Person
{
	int age;
	String name;
	Scanner sc=new Scanner(System.in);
	
	void inputPerson()
	{
		System.out.println("Enter name: ");
		name=sc.next();
		System.out.println("Enter age: ");
		age=sc.nextInt();
	}
}
