package jul4_multilvlinhritance;

public class Sports extends Marks
{
	int score;
	
	void InputScore()
	{
		System.out.println("Enter Score out of 10: ");
		score=sc.nextInt();
	}
	
	void display()
	{
		System.out.println(rollno+" "+name+" "+grde+" "+score);
	}
}
