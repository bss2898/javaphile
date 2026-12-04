import java.util.Scanner;

public class BSrS {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter rotated sorted array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int idx = rotated(arr, n);
        System.out.println("Least element is " + arr[idx] + " at index " + idx);
    }

    static int rotated(int a[], int n) {
        int l = 0, r = n - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (a[l] < a[r])
                return l;
            else if (a[mid] >= a[r])
                l = mid + 1;
            else
                r = mid;
        }
        return l;
    }
}
