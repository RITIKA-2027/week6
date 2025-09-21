package week6project;
import java.util.Scanner;
public class week64 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
   System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int max = a[0];
        int min = a[0];
        for (int i = 1; i < a.length; i++) {
            if (max < a[i]) {
                max = a[i];
            }
            if (min > a[i]) {
                min = a[i];
            }
        }
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        sc.close();
    }
}
