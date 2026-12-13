import java.util.stream.IntStream;

public class FibonicsUsingJava8
{
    public static void main()
    {
        int a[]={0,1};
        IntStream.rangeClosed(1,10).forEach(i-> {


            System.out.println(a[0]);
            int c = a[0] + a[1];
            a[0] = a[1];
            a[1] = c;

        });

    }
}
