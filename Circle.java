// Практика 3, часть 2
public class Circle {
    private double radius;
    private static int numberOfObjects;

    public Circle() {
        this(1);
    }

    public Circle(double radius) {
        this.radius = radius;
        numberOfObjects++;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public static int getNumberOfObjects() {
        return numberOfObjects;
    }
}
