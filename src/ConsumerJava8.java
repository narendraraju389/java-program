import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerJava8
{
   public  static void main()
   {
       List<String> names = Arrays.asList("Java", "Spring", "SQL");
       Consumer<String> c = name -> System.out.print(name);

       names.stream().forEach(c);

    }
}

