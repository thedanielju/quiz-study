import java.util.Arrays;

public class quiz2 {

    // 5, 4, 3, 2, 1
    // i = 1
        // index = 4
        // j = 0
        // a[j] = 5 > 4
            // a[1] = 5
            // j == -1 so it stops

    // i = 2
        // index = 3
        // j = 1
        // a[j] = 4 > 3
            // a[2] = 4
            // j = 0
            // a[1] = 5, 5 > 3
            // a[1] = 

    // pick up cards one at a time
    // compare cards to cards already in hand
    // shift bigger cards to the right
    // insert card into that spot
        // pick, compare, shift, insert

    private static void insertion2(int a[]) {
        for (int i = 1; i < a.length; i++) {
            int index = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > index) {
                a[j+1] = a[j];
                j--;
            }
            a[j + 1] = index;
        }
    }

    public static void insertion(int a[]) {
        for (int i = 1; i < a.length; i++) {
            int index = a[i]; //stores current value
            int j = i - 1; //stores pointer before current
            while (j >= 0 && a[j] > index) {
                a[j+1] = a[j];
                j--;
            }
            a[j + 1] = index;
        }
    }

    //5, 4, 3, 2, 1


    //
    // compare sequential element to all neighbors until it's the lowest
    // outer loop:
        // go through all elements

    // inner loop:
    public static void bubble(int a[]) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length-1; j++) {
                if (a[j] > a[j+1]) {
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
    }


    private static void bubble2(int a[]) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length - 1; j++ ) {
                if (a[j] > a[j+1]) {
                    //swap code
                }
            }
        }
    }


    //selection sort:
    
    public static void main(String[] args) {
        int a[] = {9, 5, 2, 4, 6, 2, 100, 1};
        bubble(a);
        System.out.println(Arrays.toString(a));
    }
}
