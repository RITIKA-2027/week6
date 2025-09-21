package week6project;

import java.util.Scanner;

public class week66 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter target element: ");
        int target = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                System.out.println("Found at index: " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Not found");
        }

        sc.close();
    }
}
