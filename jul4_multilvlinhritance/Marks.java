package jul4_multilvlinhritance;

public class Marks extends Student
{
	char grde;
	
	void InputGrade()
	{
		System.out.println("Enter Grade: ");
		grde=sc.next().charAt(0);
	}
}
