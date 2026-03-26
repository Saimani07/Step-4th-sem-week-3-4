import java.util.*;

public class Problem5 {

    static int linear(String[] a, String key) {
        for (int i = 0; i < a.length; i++)
            if (a[i].equals(key)) return i;
        return -1;
    }

    static int binary(String[] a, String key) {
        int l = 0, r = a.length - 1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (a[m].equals(key)) return m;
            if (a[m].compareTo(key) < 0) l = m + 1;
            else r = m - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] arr = {"accA", "accB", "accB", "accC"};

        System.out.println(linear(arr, "accB"));
        System.out.println(binary(arr, "accB"));
    }
}