import java.util.*;

public class db13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer: ");
        int n = sc.nextInt();
        System.out.println(n % 13 == 0 ? "Divisible by 13" : "Not divisible by 13");
    }
}
