public class ReverseNumber
{
    public static void main()
    {
        int num=121;
        int temp=num;
        int reverse=0;

        while(num>0)
        {
            int lastdigit=num%10;
            reverse=reverse*10+lastdigit;
            num=num/10;
        }
        System.out.println(reverse);
        if(reverse==temp)
        {
            System.out.print("Given number is palindrome");
        }
        else{
            System.out.print("given number is not palindrome");
        }

    }
}

