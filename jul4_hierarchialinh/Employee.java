package jul4_hierarchialinh;

public class Employee extends Person
{
	int empid;
	int salary;
	
	void inputEmp()
	{
		System.out.println("Enter Employee ID: ");
		empid=sc.nextInt();
		System.out.println("Enter Salary: ");
		salary=sc.nextInt();
	}
	
	void displayEmp()
	{
		System.out.println(name+" "+age+" "+empid+" "+salary);
	}
}
