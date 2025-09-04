package shapes;

public class Circle extends TwoDShape {
    public Circle(double radius) {
        super(radius, 0);
    }

    public double calculateArea() {
        return Math.PI * param1 * param1;
    }

    public String getName() {
        return "Circle";
    }
}