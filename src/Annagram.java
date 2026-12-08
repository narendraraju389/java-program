import java.util.HashMap;

public class Annagram
{
    public static void main(String[] args)
    {
        System.out.println("Raju");
        String s="raju";
        String s1="Hema";
        if(!(s.length() ==s1.length()))
        {
           System.out.println("it is not Annagram ");
        }
        HashMap<Character,Integer> map= new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<s1.length();i++) {
            char ch = s1.charAt(i);
            if(!map.containsKey(ch))
            {
                System.out.println("it not Annagram");
            }
        }

    }
}
