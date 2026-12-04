import java.util.Date;

public class Praktika3_Chast2_StaticTasks {
    private static class F {
        int i = 5;
        static String s = "static";

        void imethod() {
            System.out.println(i);
        }

        static void smethod() {
            System.out.println(s);
        }
    }

    private static class Counter {
        private int count;

        int getCount() {
            return count;
        }

        static long factorial(int n) {
            long result = 1;
            for (int i = 2; i <= n; i++) {
                result *= i;
            }
            return result;
        }
    }

    private static class C {
        void method01() {
            method02();
        }

        static void method02() {
            Praktika3_Chast2_Circle c = new Praktika3_Chast2_Circle();
            System.out.println("What is area " + c.getArea());
        }
    }

    public static void main(String[] args) {
        F f = new F();
        System.out.println(f.i);
        System.out.println(f.s);
        f.imethod();
        f.smethod();
        System.out.println(F.s);
        F.smethod();

        Counter counter = new Counter();
        System.out.println(counter.getCount());
        System.out.println(Counter.factorial(5));

        C c = new C();
        c.method01();

        Date[] dates = new Date[10];
        dates[0] = new Date();
        System.out.println(dates[0]);
    }
}
