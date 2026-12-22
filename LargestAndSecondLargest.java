public class main {
     public static void main(String[] args) {
         int[] arr = {12, 45, 23, 67, 34};
         int largest = Integer.MIN_VALUE;
         int secondlargest = Integer.MIN_VALUE;
         for (int i = 0; i < arr.length; i++ ) {
             if (arr[i] > largest) {
                 secondlargest = largest;
                 largest = arr[i];
             }
             else if (arr[i] > secondlargest && arr[i] != largest) {
                 secondlargest = arr[i];
             }
         }
         System.out.println("Largest element: " + largest);
         System.out.println("Second largest element:" + secondlargest);
}
    
}
 
