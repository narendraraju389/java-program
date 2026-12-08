import java.util.stream.IntStream;

public class ReverseStringUsing8
{
    public static void main()
    {
        String s="Chitti";
        IntStream.range(0,s.length()).map(i->s.length()-1-i)
                .forEach(i->System.out.println(s.charAt(i)));
    }
}
