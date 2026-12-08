import java.util.HashMap;

public class HashMapKey
{
    public static void main(String[] args)
    {
        HashMap<Integer,String > hashMap=new HashMap<>();
        hashMap.put(1,"Narendra");
        hashMap.put(2,"hema");
        hashMap.put(3,"chitti");
        System.out.println(hashMap);
        System.out.println(hashMap.entrySet());
        System.out.println(hashMap.keySet());
        System.out.println(hashMap.values());
        for(Integer i: hashMap.keySet())
        {
            System.out.println(i);
        }
        for(String str : hashMap.values())
        {
            System.out.println(str);
        }

    }
}
