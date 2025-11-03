package inheritance_Polymorphism_Abstraction;

public class Cylinder extends Volume {
    double radius;
    double height;

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public void vol() {
        double volume = 3.14d * radius * radius * height;
        System.out.println("Volume of Cylinder: " + volume);
    }
}
