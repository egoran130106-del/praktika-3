// Практика 3, часть 2
import java.util.Random;

public class CircleArray {
    public static void main(String[] args) {
        Random random = new Random();
        Circle[] circles = new Circle[10];
        double totalArea = 0;

        for (int i = 0; i < circles.length; i++) {
            circles[i] = new Circle(1 + random.nextInt(20));
            double area = circles[i].getArea();
            totalArea += area;
            System.out.println("Круг " + (i + 1) + ": радиус " +
                    circles[i].getRadius() + ", площадь " + area);
        }
        System.out.println("Общая площадь: " + totalArea);
        System.out.println("Количество кругов: " + Circle.getNumberOfObjects());
    }
}
