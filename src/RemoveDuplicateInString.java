public class RemoveDuplicateInString
{
    public static void main()
    {
        String s="narendra";
        char ch[]=s.toCharArray();
        for(int i=0;i<ch.length;i++)
        {
            boolean duplicate=false;
           for(int j=i+1;j<ch.length;j++)
           {
               if(ch[i]==ch[j])
               {
                   duplicate=true;
                   break;
               }
           }
           if(!duplicate)
           {
               System.out.println(ch[i]);
           }
        }


    }
}
