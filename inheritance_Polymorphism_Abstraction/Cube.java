package inheritance_Polymorphism_Abstraction;

public class Cube extends Volume {
    double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public void vol() {
        double volume = side*side*side;
        System.out.println("Volume of Cube: " + volume);
    }
}
