import java.util.Arrays;

public class quiz {

    // insertion sort

    // playing card
    // start with element 2 - compare with elements before it
    // insert it into the correct place by shifting larger elements one position
    // to the right (element + 1)

    // move to element 2 (arr[2]), insert it into the sorted portion

    // example (5, 3, 4, 1)
    // arr[1] = 3. 3 < 5, move  --> (3, 5)
    // arr[2] = 4. 4 < 5, 4 > 3, move (3, 4, 5)
    // arr[3] = 1. 1 < 5, 1 < 4, 1 < 3, move (1, 3, 4, 5)

    // insertion must be in place
    // 5, 3, 4, 1
    public static void insertion (int[] a) {
        for (int i = 1; i < a.length; i++) {
            int index = a[i]; //index = 3
            int j = i - 1; //j = 1-1 = 0
            while (j >= 0 && a[j] > index) {
                a[j + 1] = a[j];
                j--;
            }
            a[j+1] = index;
        }
    }

    // bubble sort

    // swaps happen in place, but we need a temporary variable
    // bubble largest element to end of array
    // nested for loop

    public static void bubble(int[] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length - 1; j++) {
                if (a[j] > a[j+1]) {
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
    }

    // selection sort
    // pick the smallest element, put it into correct position
    // start at [i = 0], assume minimum
        // go through array, find smallest value
        // swap smallest value with i = 0
    
    // in place - swaps inside original, no extra storage

    private static void selection(int a[]) {
        for (int i = 0; i < a.length-1; i++) {
            int smallest = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[smallest]) {
                    smallest = j;
                }
            }
            int temp = a[smallest];
            a[smallest] = a[i];
            a[i] = temp;
        }
    }

    // 5, 2, 3, 6, 8, 91, 30, 5
    // a[0] = 5
        // 5 < 2, a[0] = 2, a[1] = 5
            // 2 < 3, ...
            // 2 < 6 ...
            // 2 < 8
            // 2 < 91
            


    //merge sort

    //quick sort

    public static void main(String[] args) {
        int[] a = {5, 2, 3, 6, 8, 91, 30, 5};
        selection(a);
        System.out.println(Arrays.toString(a));
    }

}
