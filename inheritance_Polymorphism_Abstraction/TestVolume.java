package inheritance_Polymorphism_Abstraction;

public class TestVolume {
    public static void main(String[] args) {
        Volume cube = new Cube(4);
        cube.vol();

        System.out.println();

        Volume cylinder = new Cylinder(3, 6);
        cylinder.vol();
    }
}
