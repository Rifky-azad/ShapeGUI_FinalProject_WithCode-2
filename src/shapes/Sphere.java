package shapes;

public class Sphere extends ThreeDShape {
    public Sphere(double radius) {
        super(radius, 0);
    }

    public double calculateArea() {
        return 4 * Math.PI * param1 * param1;
    }

    public String getName() {
        return "Sphere";
    }
}