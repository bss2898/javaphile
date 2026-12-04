import java.util.*;

public class sp3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            stack.push(sc.nextInt());
        }
        Iterator<Integer> it = stack.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
