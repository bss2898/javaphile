import java.util.*;

public class psus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer: ");
        int n = sc.nextInt();
        int i = 1;
        while(n > 0) {
            n -= i;
            i += 2;
        }
        System.out.println(n == 0 ? "Perfect square" : "Not a perfect square");
    }
}
