import java.util.HashMap;
import java.util.TreeSet;

public class HashMapKeyusingTeeset
{
    public static void main()
    {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(5, "Java");
        map.put(2, "Spring Boot");
        map.put(4, "Microservices");
        map.put(1, "MySQL");
        map.put(3, "Hibernate");
        System.out.println(map);
        TreeSet<Integer> sortedTree=new TreeSet<>(map.keySet());
        System.out.println(sortedTree);
        for(Integer sort:sortedTree)
        {
            System.out.println(sort);
        }

        System.out.println("==================================");

    }


}
