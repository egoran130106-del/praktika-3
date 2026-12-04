import java.util.Random;

public class Praktika3_Chast2_CircleArray {
    public static void main(String[] args) {
        Random random = new Random();
        Praktika3_Chast2_Circle[] circles = new Praktika3_Chast2_Circle[10];
        double totalArea = 0;

        for (int i = 0; i < circles.length; i++) {
            circles[i] = new Praktika3_Chast2_Circle(1 + random.nextInt(20));
            double area = circles[i].getArea();
            totalArea += area;
            System.out.println("Круг " + (i + 1) + ": радиус " +
                    circles[i].getRadius() + ", площадь " + area);
        }
        System.out.println("Общая площадь: " + totalArea);
        System.out.println("Количество кругов: " + Praktika3_Chast2_Circle.getNumberOfObjects());
    }
}
