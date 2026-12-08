import java.util.HashMap;

public class HashMapSortTheValues
{
   public static void main()
   {
       HashMap<Integer,String> map=new HashMap<>();
       map.put(100, "Java");
       map.put(1, "Spring");
       map.put(50, "Microservices");
       map.put(20, "MySQL");
       map.put(10, "Hibernate");
        System.out.println(map);
        System.out.println(map.entrySet());
        System.out.println(map.keySet());
        System.out.println(map.values());
        String [] arr=map.values().toArray(new String[0]);
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if (arr[i].compareTo(arr[j]) > 0)
                {
                    String temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;

                }
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
