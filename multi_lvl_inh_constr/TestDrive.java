package multi_lvl_inh_constr;

import java.util.Scanner;

public class TestDrive {

	public static void main(String[] args) {
		try (Scanner ssx = new Scanner(System.in)) {
			System.out.println("Name of Student: ");
			String n=ssx.next();
			Sports s=new Sports(102,n,'S',555);
			s.display();
		}
	}

}
