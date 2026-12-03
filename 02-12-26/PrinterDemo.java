class Printer {
    void print(int value) {
        System.out.println("int: " + value);
    }
    void print(long value) {
        System.out.println("long: " + value);
    }
    void print(double value) {
        System.out.println("double: " + value);
    }
    void print(char value) {
        System.out.println("char: " + value);
    }
    void print(String value) {
        System.out.println("String: " + value);
    }
    void print(int[] value) {
        System.out.println("int array");
        for (int n : value) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
    void print(Object value) {
        System.out.println("Object: " + value);
    }
    void print(String... values) {
        System.out.println("String varargs");
        for (String s : values) {
            System.out.println(s);
        }
    }
}
public class PrinterDemo {
    public static void main(String[] args) {
        Printer p = new Printer();
        p.print(10);
        p.print(100L);
        p.print(10.5);
        p.print('A');
        p.print("Java");
        p.print(new int[]{10, 20, 30});
        short s = 5;
        byte b = 10;
        float f = 12.5f;
        p.print(s);  
        p.print(b);  
        p.print(f); 
        Integer i = 100;
        Character ch = 'B';
        p.print(i);
        p.print(ch);  
        p.print((String) null);
        p.print("a", "b");
        p.print(new String[]{"a", "b"});
    }
}
