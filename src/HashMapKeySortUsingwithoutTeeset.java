import java.util.HashMap;

public class HashMapKeySortUsingwithoutTeeset
{
    public static void main(String[] args)
    {
        HashMap<Integer,String> map =new HashMap<>();
        map.put(100, "Java");
        map.put(1, "Spring");
        map.put(50, "Microservices");
        map.put(20, "MySQL");
        map.put(10, "Hibernate");
        System.out.println(map.keySet());
        System.out.println(map.values());
        Integer[] arr=map.keySet().toArray(new Integer[0]);
        for(int i=0;i<arr.length;i++)
        {
            for (int j=i+1;j<arr.length;j++)
            {
                if(arr[i]>arr[j])
                {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }
}
