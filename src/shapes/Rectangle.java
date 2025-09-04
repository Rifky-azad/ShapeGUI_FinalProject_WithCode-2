package shapes;

public class Rectangle extends TwoDShape {
    public Rectangle(double length, double width) {
        super(length, width);
    }

    public double calculateArea() {
        return param1 * param2;
    }

    public String getName() {
        return "Rectangle";
    }
}