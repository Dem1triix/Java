package multi_lvl_inh_constr;

public class Sports extends Marks
{
	int score;
	
	Sports(int rollno,String name,char grad,int score)
	{
		super( rollno, name, grad);
		this.score=score;
	}
	
	void display()
	{
		System.out.println(rollno+" "+name+" "+grad+" "+score);
	}
}

