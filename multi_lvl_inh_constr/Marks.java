package multi_lvl_inh_constr;

public class Marks extends Student
{
	char grad;
	
	Marks(int rollno,String name,char grad)
	{
		super(rollno,name);
		this.grad=grad;
	}
}
