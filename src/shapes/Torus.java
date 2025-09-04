package shapes;

public class Torus extends ThreeDShape {
    public Torus(double majorRadius, double minorRadius) {
        super(majorRadius, minorRadius);
    }

    public double calculateArea() {
        return 4 * Math.PI * Math.PI * param1 * param2;
    }

    public String getName() {
        return "Torus";
    }
}