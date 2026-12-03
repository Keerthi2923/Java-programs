class Calculator {
    int add(int a, int b) {
        System.out.println("Two int values");
        return a + b;
    }
    double add(double a, double b) {
        System.out.println("Two double values");
        return a + b;
    }
    double add(int a, double b) {
        System.out.println("Int and double");
        return a + b;
    }
    int add(int a, int b, int c) {
        System.out.println("Three int values");
        return a + b + c;
    }
    int add(int... numbers) {
        System.out.println("Varargs method");
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return sum;
    }
    double area(double radius) {
        System.out.println("Circle area");
        return 3.14 * radius * radius;
    }
    double area(double length, double width) {
        System.out.println("Rectangle area");
        return length * width;
    }
    double area(double base, double height, boolean triangle) {
        System.out.println("Triangle area");
        return 0.5 * base * height;
    }
}
public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Result: " + c.add(10, 20));
        System.out.println("Result: " + c.add(10.5, 20.5));
        System.out.println("Result: " + c.add(10, 20.5));
        System.out.println("Result: " + c.add(10, 20, 30));
        System.out.println("Result: " + c.add());
        System.out.println("Result: " + c.add(5, 10L));
        System.out.println("Result: " + c.add('a', 1));
        System.out.println("Circle: " + c.area(5.0));
        System.out.println("Rectangle: " + c.area(5.0, 4.0));
        System.out.println("Triangle: " +
                c.area(5.0, 4.0, true));
    }
}
