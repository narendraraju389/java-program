public class Fibonics
{
   public  static void main()
   {
       int a=0;
       int b=1;
       for(int i=1;i<=10;i++)
       {
           System.out.println(a);
           int c=a+b;
           a=b;
           b=c;
       }

    }
}
