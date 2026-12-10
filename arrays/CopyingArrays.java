import java.util.Arrays;

public class CopyingArrays {

    public static void main(String[] args) {
        // Creates an array and assigns its reference to b.
        int[] a = {10, 20, 30, 40, 50};
        int[] b = a;

        // Modifies the first element of the shared array.
        b[0] = 999;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));

        /*
         * Both variables point to the same array in memory.
         * Therefore, modifying an element through b also affects a.
         */

        // Creates a new array with the same length as a.
        int[] c = new int[a.length];

        // Copies each element from a into c.
        for (int i = 0; i < c.length; i++) {
            c[i] = a[i];
        }

        // Modifies the first element of the independent array.
        c[0] = 111;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(c));
    }
}