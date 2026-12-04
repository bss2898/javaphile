import java.util.*;

public class qp2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new LinkedList<>();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            queue.add(sc.nextInt());
        }
        for(Integer num : queue) {
            System.out.println(num);
        }
    }
}
