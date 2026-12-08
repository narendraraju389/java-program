public class MoveZeros
{
    public static void main()
    {
        int arr []={9,6,8,0,3,0};
        int index=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=0)
            {
                arr[index]=arr[i];
                index++;
            }
        }
        while(index<arr.length)
        {
            arr[index]=0;
            index++;
        }

        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
