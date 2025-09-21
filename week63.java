package week6project;
import java.util.Scanner;
public class week63 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Before swapping: ");
        for (int num : a) {
            System.out.print(num + " ");
        }
        System.out.println();

     
        if (n > 1) {  
            int temp = a[0];
            a[0] = a[a.length - 1];
            a[a.length - 1] = temp;
        }
        System.out.print("After swapping: ");
        for (int num : a) {
            System.out.print(num + " ");
        }
        System.out.println();

        sc.close();
    }
}
