public class main {
     public static void main(String[] args) {
         int[] arr = {25, 10, 45, 5, 30};
         int smallest = Integer.MAX_VALUE;
         int secondSmallest = Integer.MAX_VALUE;
         for (int i = 0; i < arr.length; i++ ) {
             if (arr[i] < smallest) {
                 secondSmallest = smallest;
                 smallest = arr[i];
             }
             else if (arr[i] < secondSmallest && arr[i] != smallest) {
                 secondSmallest = arr[i];
             }
         }
         System.out.println("Smallest element: " + smallest);
         System.out.println("Second smallest element:" + secondSmallest);
}
    
}
 
