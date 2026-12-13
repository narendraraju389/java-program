public class Factorial
{
    public static void main(String[] args)
    {
        int fact=1;
        for (int i = 1; i <= 10; i++)
        {
            fact=fact*i;

            System.out.println("the factorial of given number is"+ fact);

        }
        System.out.print("the factorial of given number is"+ fact);
    }
}
