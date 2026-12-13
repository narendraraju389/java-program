public class ThirdHighest
{
   public  static void main(String[] args)
   {
       int arr[]= {30,50,20,90,80};
       int firstlargest=Integer.MIN_VALUE;
       int secondLargest=Integer.MIN_VALUE;
       int thirdLargest=Integer.MIN_VALUE;
       for(int i=0;i<arr.length;i++) {
           if (arr[i] > firstlargest) {
               thirdLargest = secondLargest;
               secondLargest = firstlargest;
               firstlargest = arr[i];
           } else if (arr[i] > secondLargest && arr[i] != firstlargest) {
               thirdLargest = secondLargest;
               secondLargest = arr[i];
           } else if (arr[i] > thirdLargest && arr[i] != firstlargest && arr[i] != secondLargest) {
               thirdLargest = arr[i];

           }

       }

       System.out.println("First Largest: " + firstlargest);
       System.out.println("Second Largest: " + secondLargest);
       System.out.println("Second Largest: " + thirdLargest);


    }
}
