package methodoverriding;

public class TestingFruits {
	public static void main(String[] args) {
		Apple a=new Apple();
		a.eat("red");
		
		Fruit f=new Apple();
		f.eat("green");
	}
}
