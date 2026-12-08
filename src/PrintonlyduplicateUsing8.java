import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class PrintonlyduplicateUsing8
{
    public static void main()
    {
        String str="chitti";
        String  s[]=str.split("");
        Set<String> set=new HashSet<>();
        Arrays.stream(s).filter(n->!set.add(n)).distinct().
                forEach(n->System.out.println(n));

    }
}
