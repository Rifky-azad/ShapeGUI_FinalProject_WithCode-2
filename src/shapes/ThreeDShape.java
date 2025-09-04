package shapes;

/**
 * ThreeDShape.java
 * Abstract base class for 3D shapes.
 */
public abstract class ThreeDShape implements Shape {
    protected double param1, param2;

    public ThreeDShape(double param1, double param2) {
        this.param1 = param1;
        this.param2 = param2;
    }
}