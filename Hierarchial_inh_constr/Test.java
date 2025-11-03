package Hierarchial_inh_constr;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
    	Scanner ssx=new Scanner(System.in);
    	
    	System.out.println("Enter name of Employee: ");
    	String empn=ssx.next();
    	
        Employee emp = new Employee(empn, 30, 191,100000);
        emp.EmpDisplay();

        System.out.println();

        System.out.println("Enter name of Student: ");
    	String stun=ssx.next();
    	
        Student stu = new Student(stun, 20, 100, 98);
        stu.displayStudent();
    }
}

