import java.util.*;

public class qp4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new LinkedList<>();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            queue.add(sc.nextInt());
        }
        queue.forEach(num -> System.out.println(num));
    }
}
