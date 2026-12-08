import java.util.Locale;

public class VowelsInString
{
   public  static void main()
   {
       String s="Narendra";
       s= s.toLowerCase();
       char ch [] =s.toCharArray();
       for(int i=0;i<ch.length;i++)
       {
           if(ch[i]== 'a'|| ch[i]== 'e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u')
           {
               System.out.println(ch[i]);
           }
       }




    }
}
