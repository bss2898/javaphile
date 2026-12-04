import java.util.*;

public class db2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer in string form: ");
        String num = sc.next();
        char lastDigit = num.charAt(num.length() - 1);
        if((lastDigit - '0') % 2 == 0) {
            System.out.println("Divisible by 2");
        } else {
            System.out.println("Not divisible by 2");
        }
    }
}
