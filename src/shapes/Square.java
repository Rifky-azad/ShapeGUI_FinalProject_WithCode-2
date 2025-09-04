package shapes;

public class Square extends TwoDShape {
    public Square(double side) {
        super(side, 0);
    }

    public double calculateArea() {
        return param1 * param1;
    }

    public String getName() {
        return "Square";
    }
}