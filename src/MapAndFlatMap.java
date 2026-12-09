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

      System.out.println("=============================================");
        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );
        numbers.stream()
                .flatMap(list -> list.stream())
                .forEach(System.out::println);

    }
}
