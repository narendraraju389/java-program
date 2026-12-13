public class Swap
{
    public static void main() {
        int a = 10;
        int b = 20;
        System.out.println("without swap" + a);
        System.out.println("without swap " + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println(a);
        System.out.println(b);


        int n = 80;
        int l = 90;
        System.out.println("without swap" + n);
        System.out.println("without swap " + l);
        n=n+l;
        l=n-l;
        n=n-l;
        System.out.println("without swap" + n);
        System.out.println("without swap " + l);


    }

}
