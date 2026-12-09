import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapAndFlatMap
{
    public static void main()
    {
        System.out.println("Narendra");
        List<String> names = Arrays.asList("Java", "Spring", "SQL");
            List<Integer>  result=names.stream().map(name->name.length()).collect(Collectors.toList());
            System.out.println(result);

    }
}
