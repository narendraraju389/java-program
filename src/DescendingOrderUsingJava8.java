import java.util.Arrays;
import java.util.Comparator;

public class DescendingOrderUsingJava8
{
    public static void main()
    {
        int arr[]={4,6,2,1,10,88,6};

        int result[]=Arrays.stream(arr).sorted().toArray();
        for(int i=result.length-1;i>=0;i--)
        {
            System.out.println(result[i]);
        }
    }
}
