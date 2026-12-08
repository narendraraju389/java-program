import java.util.Arrays;

public class AscendingOderUsingJava8
{
   public  static void main()
   {
        int arr[]={3,6,9,10,8,1};
       int result[]=Arrays.stream(arr).sorted().toArray();

       for(int i:result)
       {
           System.out.println(i);
       }
    }
}
