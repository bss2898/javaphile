import java.util.*;

public class qp1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new LinkedList<>();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            queue.add(sc.nextInt());
        }
        Integer[] arr = queue.toArray(new Integer[0]);
        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
