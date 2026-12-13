public class Aramstrong
{
    public static void main()
    {
        int num=153;
        int sum=0;
        int temp=num;
        while(num>0)
        {
            int rem=num%10;
            int power=rem*rem*rem;
            sum=sum+power;
            num=num/10;
        }
        if(temp==sum)
        {
            System.out.print("Given  number is armstrong number");
        }
        else {
            System.out.print("Given number is not armstrong number");
        }

    }
}
