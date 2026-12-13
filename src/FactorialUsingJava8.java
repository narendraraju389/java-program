import java.util.stream.IntStream;

public class FactorialUsingJava8
{
    public static void main()
    {
        //reduce syntax
//        reduce() is a terminal operation in the Java Stream API. It combines multiple elements into one final result
//            .reduce(initialValue, (a, b) -> operation);
       int fact= IntStream.rangeClosed(1,5).reduce(1,(a,b)->a*b);
       System.out.print(fact);

    }
}
