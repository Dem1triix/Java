package Hierarchial_inh_constr;

public class Employee extends Person {
    int empid;
    int salary;

    Employee(String name, int age, int empid,int salary) {
        super(name, age);
        this.empid = empid;
        this.salary=salary;
    }
    
    void EmpDisplay()
    {
    	System.out.println("Name: "+name+"\nAge: "+age+"\nEmployeeID: "+empid+"\nSalary: "+salary);
    }
}
