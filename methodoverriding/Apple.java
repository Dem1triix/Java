package methodoverriding;

public class Apple extends Fruit{
	void eat(String color)
	{
		super.eat("Sweet");
		System.out.println("Eating fruits "+color);
	
	}
}
