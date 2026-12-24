import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {

        int arr[] = {509, 343, 811, 144, 2677};

        // Ascending Order
        int asc[] = arr.clone();

        for (int i = 0; i < asc.length - 1; i++) {
            for (int j = 0; j < asc.length - 1 - i; j++) {

                if (asc[j] > asc[j + 1]) {
                    int temp = asc[j];
                    asc[j] = asc[j + 1];
                    asc[j + 1] = temp;
                }
            }
        }

        // Descending Order
        int desc[] = arr.clone();

        for (int i = 0; i < desc.length - 1; i++) {
            for (int j = 0; j < desc.length - 1 - i; j++) {

                if (desc[j] < desc[j + 1]) {
                    int temp = desc[j];
                    desc[j] = desc[j + 1];
                    desc[j + 1] = temp;
                }
            }
        }

        System.out.println("Ascending: " + Arrays.toString(asc));
        System.out.println("Descending: " + Arrays.toString(desc));
    }
}











