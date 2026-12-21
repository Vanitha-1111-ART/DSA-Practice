import java.util.*;

public class num {
    public static void main(String[] args) {
        int n = 5;
        count(n, 0);
    }

    public static void count(int n, int s) {

        if (s > n) {
            return;
        }

        System.out.println(s);

        count(n, s + 1);
        count(n, s - 1);
        if (s <0) {
            return;
        }
        System.out.println(s);
    }
}