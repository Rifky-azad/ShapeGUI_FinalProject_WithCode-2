package shapes;

public class Cube extends ThreeDShape {
    public Cube(double side) {
        super(side, 0);
    }

    public double calculateArea() {
        return 6 * param1 * param1;
    }

    public String getName() {
        return "Cube";
    }
}