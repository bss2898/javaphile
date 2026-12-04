import java.util.*;

public class sp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            stack.push(sc.nextInt());
        }
        for(int i = 0; i < stack.size(); i++) {
            System.out.println(stack.get(i));
        }
    }
}
