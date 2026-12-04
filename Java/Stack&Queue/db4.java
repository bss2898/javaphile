import java.util.*;

public class db4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer in string form: ");
        String num = sc.next();
        int lastTwo = num.length() >= 2 ? Integer.parseInt(num.substring(num.length() - 2)) : Integer.parseInt(num);
        System.out.println(lastTwo % 4 == 0 ? "Divisible by 4" : "Not divisible by 4");
    }
}
