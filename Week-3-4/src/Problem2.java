import java.util.*;

class Client {
    String name;
    int risk;

    Client(String n, int r) {
        name = n;
        risk = r;
    }

    public String toString() {
        return name + ":" + risk;
    }
}

public class Problem2 {
    static void bubble(Client[] a) {
        for (int i = 0; i < a.length - 1; i++)
            for (int j = 0; j < a.length - i - 1; j++)
                if (a[j].risk > a[j + 1].risk) {
                    Client t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                }
    }

    static void insertion(Client[] a) {
        for (int i = 1; i < a.length; i++) {
            Client key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j].risk < key.risk) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Client[] arr = {
                new Client("C", 80),
                new Client("A", 20),
                new Client("B", 50)
        };

        bubble(arr);
        System.out.println(Arrays.toString(arr));

        insertion(arr);
        System.out.println(Arrays.toString(arr));

        System.out.println("Top Risk: " + arr[0]);
    }
}