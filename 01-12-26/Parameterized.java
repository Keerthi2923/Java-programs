public class Parameterized
{
   Parameterized(int x, int n)
    {
        double sum = 1.0;
        for(int i = 1; i <= n; i++)
        {
            sum = sum + (1.0 / Math.pow(x, i));
        }
        System.out.println("Sum = " + sum);
    }
    public static void main(String[] args)
    {
        Parameterized s = new Parameterized(2, 4);
    }
}
