public class TypePromotion {
    public static void main(String[] args) {
        byte a = 10;
        byte b = 20;
        Object result1 = a + b;
        System.out.println("Byte + Byte = " + result1);
        System.out.println("Result Type: " +
                result1.getClass().getSimpleName());
        char ch = 'A';
        int num = 10;
        Object result2 = ch + num;
        System.out.println("\nChar + Int = " + result2);
        System.out.println("Result Type: " +
                result2.getClass().getSimpleName());
        int x = 5;
        double intermediate = x * 2.5;
        x *= 2.5;
        Object result3 = x;
        System.out.println("\nDouble Intermediate = " +
                intermediate);
        System.out.println("After x *= 2.5: " + x);
        System.out.println("Result Type: " +
                result3.getClass().getSimpleName());
        Object result4 = 5 / 2;
        Object result5 = 5 / 2.0;
        System.out.println("\nInteger Division = " +
                result4);
        System.out.println("Integer Division Type: " +
                result4.getClass().getSimpleName());
        System.out.println("Floating Division = " +
                result5);
        System.out.println("Floating Division Type: " +
                result5.getClass().getSimpleName());
        int large = 16777217;
        float f = large;
        Object result6 = f;
        System.out.println("\nOriginal int = " + large);
        System.out.println("Converted float = " + f);
        System.out.println("Result Type: " +
                result6.getClass().getSimpleName());
    }
}
