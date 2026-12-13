public class StringPalindrome
{
    public static void main()
    {
        String s="mam";
        String reverse="";
        String temp=s;
        char ch[]=s.toCharArray();
        for(int i=ch.length-1;i>=0;i--)
        {
            reverse=reverse+ch[i];

        }
        System.out.println(reverse);
        if(reverse.equals(temp))
        {
            System.out.println("Given string is palindrome");
        }
        else {
            System.out.println("Given string is not palindrome");
        }
    }
}
