package shapes;

public class ShapeFactory {
    public static Shape createShape(String name, double param1, double param2) {
        return switch (name.toLowerCase()) {
            case "circle" -> new Circle(param1);
            case "square" -> new Square(param1);
            case "triangle" -> new Triangle(param1, param2);
            case "rectangle" -> new Rectangle(param1, param2);
            case "sphere" -> new Sphere(param1);
            case "cube" -> new Cube(param1);
            case "cone" -> new Cone(param1, param2);
            case "cylinder" -> new Cylinder(param1, param2);
            case "torus" -> new Torus(param1, param2);
            default -> throw new IllegalArgumentException("Invalid shape type");
        };
    }
}