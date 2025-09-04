package shapes;

/**
 * TwoDShape.java
 * Abstract base class for 2D shapes.
 */
public abstract class TwoDShape implements Shape {
    protected double param1, param2;

    public TwoDShape(double param1, double param2) {
        this.param1 = param1;
        this.param2 = param2;
    }
}