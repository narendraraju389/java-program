import java.util.Optional;

public class OptionalUsingJava8
{
    public static void main()
    {
        String name="";
        System.out.println(name.length());
        System.out.println(name.isEmpty());
        System.out.println(name==null);
        System.out.println("=======================");
        String name1=null;
        //System.out.print(name1.length());
        Optional<String> optionalS=Optional.ofNullable(name1);
        System.out.print(optionalS.get());





    }
}
