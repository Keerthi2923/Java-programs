public class SafeMath {
    static long add(int a, int b) {
        return (long) a + b;
    }
    static long multiply(int a, int b) {
        return (long) a * b;
    }
    static byte toByte(int value) {
        if (value < -128 || value > 127) {
            throw new ArithmeticException(
                    "Byte overflow: " + value);
        }
        return (byte) value;
    }
    public static void main(String[] args) {
        System.out.println("Addition: " +
                add(Integer.MAX_VALUE, 1));
        System.out.println("Multiplication: " +
                multiply(100000, 100000));
        try {
            System.out.println("Byte value: " +
                    toByte(200));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
