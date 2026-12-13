public class SecondHighestArray
{
    public static void main(String[] args)
    {
        int firstLargest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        int [] arr={50,30,40,70,90};
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>firstLargest)
            {
                secondLargest=firstLargest;
                firstLargest=arr[i];
            }
            else if(arr[i]>secondLargest && arr[i]!=firstLargest)
            {
                secondLargest=arr[i];
            }
        }
        System.out.println("First Largest: " + firstLargest);
        System.out.println("Second Largest: " + secondLargest);
    }
}
