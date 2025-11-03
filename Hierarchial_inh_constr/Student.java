package Hierarchial_inh_constr;

public class Student extends Person {
    int rollno;
    int marks;

    public Student(String name, int age, int rollno, int marks)
    {
        super(name, age);
        this.rollno =rollno;
        this.marks=marks;
    }
    
    void displayStudent()
    {
        System.out.println("Name: "+name+"\nAge: "+age+"\nRoll No: "+rollno+"\nMarks: "+marks);
    }
}
