import java.util.Arrays;
import java.util.stream.IntStream;

public class MoveZeroUsingJava8
{
   public static void main()
   {
       int arr[]={5,7,0,2,7,0};

      int result[]= IntStream.concat(Arrays.stream(arr).filter(n->n!=0),
                          Arrays.stream(arr).filter(n->n==0)).toArray();

      for(int i:result)
      {
          System.out.println(i);
      }

    }
}
