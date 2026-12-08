import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicateUsingjava8
{
   public  static void main()
   {
        String str="narendra";
        String s[]=str.split("");
      Set<String>  result=Arrays.stream(s).distinct().collect(Collectors.toSet());
      System.out.println(result);

    }

}
