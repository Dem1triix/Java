package jul4_singlelvl;

public class Marks extends Student
{
	char grd;
	
	void InputGrade()
	{
		System.out.println("Enter Grade: ");
		grd=sc.next().charAt(0);
	}
	
	void display()
	{
		System.out.println(rollno+" "+name+" "+grd);
	}
}
