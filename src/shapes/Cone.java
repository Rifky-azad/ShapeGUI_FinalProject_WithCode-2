package shapes;

public class Cone extends ThreeDShape {
    public Cone(double radius, double height) {
        super(radius, height);
    }

    public double calculateArea() {
        return Math.PI * param1 * (param1 + Math.sqrt(param1 * param1 + param2 * param2));
    }

    public String getName() {
        return "Cone";
    }
}