package jul4_hierarchialinh;

public class Student extends Person{
	int rollno;
	int marks;
	
	void inputStudent()
	{
		System.out.println("Enter Rollno: ");
		rollno=sc.nextInt();
		System.out.println("Enter marks: ");
		marks=sc.nextInt();
	}
	void displayStu()
	{
		System.out.println(name+" "+age+" "+rollno+" "+marks);
	}
}
