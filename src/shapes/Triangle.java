package shapes;

public class Triangle extends TwoDShape {
    public Triangle(double base, double height) {
        super(base, height);
    }

    public double calculateArea() {
        return 0.5 * param1 * param2;
    }

    public String getName() {
        return "Triangle";
    }
}