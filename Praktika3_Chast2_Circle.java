public class Praktika3_Chast2_Circle {
    private double radius;
    private static int numberOfObjects;

    public Praktika3_Chast2_Circle() {
        this(1);
    }

    public Praktika3_Chast2_Circle(double radius) {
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
