package lecture3_loop;

import java.util.Arrays;
import java.util.Scanner;

public class Median {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Too: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println(i + 1 + "-р оноо");
            scores[i] = sc.nextInt();
        }
        Arrays.sort(scores);
        System.out.print("Эрэмбэлсэн: ");
        System.out.println(Arrays.toString(scores));

        int diff = scores[n - 1] - scores[0];
        double median = 0;
        if (n % 2 != 0) {
            median = scores[n / 2];
        } else {
            int mid1 = ((n / 2) - 1);
            int mid2 = n / 2;
            median = (double) (scores[mid1] + scores[mid2]) / 2.0;
            System.out.printf("( %d + %d )/ 2\n", scores[mid1] , scores[mid2] );
        }
        System.out.println("Медиан: " + median);
        System.out.println("Зөрүү: " + diff);
    }
}
