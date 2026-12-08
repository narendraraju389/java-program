import java.util.Comparator;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeSet;

public class HashMapKeyusingjava8
{
   public static void main()
    {
        HashMap<Integer,String> map =new HashMap<>();
        map.put(100, "Java");
        map.put(1, "Spring");
        map.put(50, "Microservices");
        map.put(20, "MySQL");
        map.put(10, "Hibernate");
        System.out.println(map.keySet());
        System.out.println(map.values());
        map.keySet().stream().sorted().forEach(key->System.out.println(key));
        System.out.println("======================================================");
        map.keySet().stream().sorted(Comparator.reverseOrder()).forEach(key->System.out.println(key));


        Set<Integer> sortedKeys = new TreeSet<>(map.keySet());
        System.out.print("===================================================");

        sortedKeys.forEach(key->System.out.println(key));

    }
}
