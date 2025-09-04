package shapes;

public class Cylinder extends ThreeDShape {
    public Cylinder(double radius, double height) {
        super(radius, height);
    }

    public double calculateArea() {
        return 2 * Math.PI * param1 * (param1 + param2);
    }

    public String getName() {
        return "Cylinder";
    }
}